package StackAndQueue.src;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class LFUCache {

    private static class Node {
        int key,val,freq;
        Node prev,next;

        public Node(int key, int val) {
            this.key = key;
            this.val = val;
            this.freq = 1;
        }
    }

    int capacity;
    int currSize;
    int minFrequency;
    Map<Integer, Node> cache;
    Map<Integer, LinkedList<Node>> frequencyMap;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        currSize = 0;
        minFrequency = 0;

        cache = new HashMap<>();
        frequencyMap = new HashMap<>();
    }

    public int get(int key) {
        Node node = cache.get(key);
        if (node == null)
            return -1;
        updateNode(node);
        return node.val;
    }

    public void put(int key, int value) {
        if (capacity == 0)
            return;

        if (cache.containsKey(key)) {
            Node node = cache.get(key);
            node.val = value;
            updateNode(node);
            return;
        }

        if (currSize >= capacity) {
            LinkedList<Node> minFreqList = frequencyMap.get(minFrequency);
            Node evicted = minFreqList.removeFirst();
            cache.remove(evicted.key);
            currSize--;
        }

        Node newNode = new Node(key, value);
        LinkedList<Node> list;

        if (frequencyMap.containsKey(1))
            list = frequencyMap.get(1);
        else {
            list = new LinkedList<>();
            frequencyMap.put(1, list);
        }

        list.add(newNode);
        cache.put(key, newNode);
        minFrequency = 1;
        currSize++;
    }

    private void updateNode(Node node) {
        int freq = node.freq;
        LinkedList<Node> list = frequencyMap.get(freq);
        list.remove(node);

        if (freq == minFrequency && list.isEmpty())
            minFrequency++;

        node.freq++;

        LinkedList<Node> newList = frequencyMap.getOrDefault(node.freq, new LinkedList<>());
        newList.add(node);
        frequencyMap.put(node.freq, newList);
    }
}