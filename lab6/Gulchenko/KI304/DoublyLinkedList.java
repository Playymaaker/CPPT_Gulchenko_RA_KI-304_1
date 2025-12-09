/****************************************************************************
* Copyright (c) 2025 Lviv Polytechnic National University.
* All Rights Reserved.
*
* This program and the accompanying materials are made available under the terms
* of the Academic Free License v. 3.0 which accompanies this distribution, and is
* available at https://opensource.org/license/afl-3-0-php/
*
* SPDX-License-Identifier: AFL-3.0
****************************************************************************/

package lab6.Gulchenko.KI304;

import java.util.NoSuchElementException;

/**
 * Параметризований двозв’язний список.
 * 
 * @param <T> Тип елементів, що реалізує інтерфейс Comparable
 */
public class DoublyLinkedList<T extends Comparable<T>> {

    /** Внутрішній клас вузла списку */
    private class Node {
        T data;
        Node next;
        Node prev;

        Node(T data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    /** Додавання елемента в кінець списку */
    public void add(T data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
        System.out.println("Added: " + data);
    }

    /** Видалення елемента за індексом */
    public void remove(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("Invalid index");

        Node current = head;
        for (int i = 0; i < index; i++)
            current = current.next;

        if (current.prev != null)
            current.prev.next = current.next;
        else
            head = current.next;

        if (current.next != null)
            current.next.prev = current.prev;
        else
            tail = current.prev;

        size--;
        System.out.println("Removed: " + current.data);
    }

    /** Отримати елемент за індексом */
    public T get(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("Invalid index");
        Node current = head;
        for (int i = 0; i < index; i++)
            current = current.next;
        return current.data;
    }

    /** Пошук максимального елемента */
    public T findMax() {
        if (head == null)
            throw new NoSuchElementException("List is empty");

        Node current = head;
        T max = current.data;
        while (current != null) {
            if (current.data.compareTo(max) > 0)
                max = current.data;
            current = current.next;
        }
        return max;
    }

    /** Вивести всі елементи списку */
    public void printAll() {
        Node current = head;
        System.out.println("List contents:");
        while (current != null) {
            System.out.println(" - " + current.data);
            current = current.next;
        }
    }

    /** Розмір списку */
    public int size() {
        return size;
    }
}
