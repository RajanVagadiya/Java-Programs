package DSAPrograms;

import java.util.ArrayList;
import java.util.Stack;

public class StackUsingDSA {

    // ! Implement using LinkedList
    // private static class Node {
    // int data;
    // Node next;

    // Node(int data) {
    // this.data = data;
    // next = null;
    // }
    // }

    // static class Stack {
    // public static Node head = null;

    // public static void push(int data) {
    // Node newNode = new Node(data);

    // if (head == null) {
    // head = newNode;
    // return;
    // }
    // newNode.next = head;
    // head = newNode;
    // }

    // public static boolean isEmpty() {
    // return head == null;
    // }

    // public static int pop() {
    // if (isEmpty()) {
    // return -1;
    // }
    // Node top = head;
    // head = head.next;
    // return top.data;
    // }

    // public static int peek() {
    // if (isEmpty()) {
    // return -1;
    // }
    // Node top = head;
    // return top.data;
    // }
    // }

    // ! Implement using Arraylist

    static class StackCF {
        // static ArrayList<Integer> list = new ArrayList<>();

        // public static boolean isEmpty() {
        // return list.size() == 0;
        // }

        // // Push

        // public static void push(int data) {
        // list.add(data);
        // }

        // // Pop
        // public static int pop() {
        // if (isEmpty()) {
        // return -1;
        // }
        // int top = list.get(list.size() - 1);
        // list.remove(list.size() - 1);
        // return top;
        // }

        // // Peak
        // public static int peak() {
        // if (isEmpty()) {
        // return -1;
        // }
        // return list.get(list.size() - 1);

        // }

        // ! Implement using collection framework
        public static void pushAtBottom(int data, Stack<Integer> stack) {
            if (stack.isEmpty()) {
                stack.push(data);
            } else {
                int top = stack.pop();
                pushAtBottom(data, stack);
                stack.push(top);
            }

        }

        public static void reverse(Stack<Integer> stack) {
            if (stack.isEmpty()) {
                return;
            } else {

                int top = stack.pop();
                reverse(stack);
                pushAtBottom(top, stack);
            }

        }
    }

    public static void main(String[] args) {
        // Stack stack = new Stack();
        // Stack.push(1);
        // Stack.push(2);
        // Stack.push(3);
        // Stack.push(9);

        // while (!Stack.isEmpty()) {
        // System.out.println(Stack.peak());
        // Stack.pop();
        // }

        // ! Implement using collection Framework

        Stack<Integer> stack = new Stack<>();
        System.out.println("Implementation of stack DS : ");
        stack.push(1);
        stack.push(2);
        stack.push(3);
        // StackCF.pushAtBottom(12, stack);
        StackCF.reverse(stack);

        while (!stack.isEmpty()) {
            System.out.println(stack.peek());
            stack.pop();
        }
    }
}
