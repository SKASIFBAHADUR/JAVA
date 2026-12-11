# Java `LinkedList` --- Internal Memory Structure

## 1. What happens when a `LinkedList` is created?

``` java
LinkedList<String> names = new LinkedList<>();

names.add("bahadur");
names.add("roshna");
names.add("sohel");
```

-   A `LinkedList` object is created on the heap.
-   The local variable `names` stores a reference to that `LinkedList`
    object.
-   Java's `LinkedList` uses a **doubly linked list** internally.
-   Each element is held by a separate internal `Node` object.
-   Each Node contains the element reference and links to the previous
    and next nodes.

## 2. Memory layout

> This is a conceptual memory layout. It does not represent exact
> physical heap addresses.

``` text
                         STACK
                  +------------------+
                  | names            |
                  | reference        |
                  +--------+---------+
                           |
                           | points to
                           v
                         HEAP
        +--------------------------------------+
        |             LinkedList object        |
        |                                      |
        |  size  = 3                           |
        |  first ------------------------------+------+
        |  last  -----------------------------------+ |
        +--------------------------------------+   | |
                                                   | |
                  +--------------------------------+ |
                  |                                  |
                  v                                  v
       +----------------------+          +----------------------+
       |       Node 1         |          |       Node 3         |
       |                      |          |                      |
       | prev = null          |          | prev = Node 2        |
       | item = ref to        |          | item = ref to        |
       |        "bahadur"     |          |        "sohel"       |
       | next = Node 2        |          | next = null          |
       +----------+-----------+          +----------------------+
                  |
                  | next
                  v
       +----------------------+
       |       Node 2         |
       |                      |
       | prev = Node 1        |
       | item = ref to        |
       |        "roshna"      |
       | next = Node 3        |
       +----------------------+

        String objects referenced by each Node:

        "bahadur"       "roshna"        "sohel"
```

The `first` and `last` fields belong to the LinkedList object. Each Node
has `item`, `prev`, and `next` fields.

## 3. What does each Node contain?

Conceptually, Java's internal Node structure is similar to:

``` java
private static class Node<E> {
    E item;
    Node<E> next;
    Node<E> prev;
}
```

  Field    Purpose
  -------- ----------------------------------------------
  `item`   Reference to the element stored in this node
  `next`   Reference to the next Node
  `prev`   Reference to the previous Node

A Node is an object of its own. The element it refers to is a separate
object when the element is an object such as a `String`.

## 4. The important LinkedList fields

The LinkedList object maintains:

  Field     Meaning
  --------- ----------------------------------------
  `first`   Reference to the first Node
  `last`    Reference to the last Node
  `size`    Number of elements / nodes in the list

Unlike `ArrayList`, LinkedList does not use a backing `Object[]` array
with a capacity.

## 5. Three levels of references

Remember this chain:

1.  `names` → reference to the `LinkedList` object.
2.  `first` / `last` → references to Node objects.
3.  A Node's `item` → reference to the actual element object, such as a
    String.

The `next` and `prev` fields connect Node objects to one another.

## 6. Why is it called a doubly linked list?

Each Node has two links:

-   `next` points to the next Node.
-   `prev` points to the previous Node.

For three nodes:

``` text
null <- [A] <-> [B] <-> [C] -> null
```

-   The first Node's `prev` is `null`.
-   The last Node's `next` is `null`.
-   The middle Node has both a previous and a next Node.

## 7. ArrayList vs LinkedList --- memory structure

  -----------------------------------------------------------------------
  ArrayList                           LinkedList
  ----------------------------------- -----------------------------------
  Uses a backing `Object[]` array     Uses individual Node objects

  Array slots store element           Each Node's `item` stores an
  references                          element reference

  Maintains `size` and backing-array  Maintains `size`, `first`, and
  capacity                            `last`

  No per-element `prev` / `next`      Each Node has `prev` and `next`
  links                               links
  -----------------------------------------------------------------------

## 8. Quick revision

-   Creating a LinkedList creates a LinkedList object.
-   The local variable stores a reference to that object.
-   Java's LinkedList is a doubly linked list.
-   Each element is held by a separate Node object.
-   Each Node has three fields: `item`, `next`, and `prev`.
-   `item` refers to the actual element object.
-   `next` and `prev` refer to neighboring Node objects.
-   `first` points to the first Node.
-   `last` points to the last Node.
-   `size` tracks the number of elements.
-   LinkedList does not maintain an ArrayList-style backing array or
    array capacity.

## 9. Knowledge check

Given:

``` java
LinkedList<String> names = new LinkedList<>();
names.add("A");
names.add("B");
names.add("C");
```

1.  What does `names` reference?
2.  What does `first` reference?
3.  What does Node 1's `next` reference?
4.  What does Node 2's `item` reference?
5.  What is the value of `prev` in the first Node?
6.  What is the value of `next` in the last Node?
7.  Does LinkedList use a backing `Object[]` array like ArrayList?
