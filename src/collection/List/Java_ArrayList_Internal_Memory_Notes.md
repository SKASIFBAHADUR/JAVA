# Java `ArrayList` --- Internal Memory Structure

## 1. What happens when an `ArrayList` is created?

``` java
ArrayList<String> list = new ArrayList<>();

list.add("bahadur");
list.add("roshna");
list.add("sohel");
```

-   An `ArrayList` object is created on the heap.
-   The local variable `list` stores a reference to that `ArrayList`
    object.
-   The `ArrayList` maintains an internal backing array called
    `elementData`.
-   The backing array stores **references to elements**, not the actual
    `String` objects.

> Important: The following diagram is a conceptual memory layout. It
> does not represent exact physical heap addresses.

## 2. Memory layout

``` text
                    STACK
              +----------------+
              | list           |
              | reference      |
              +-------+--------+
                      |
                      | points to
                      v
                    HEAP
        +--------------------------------+
        |          ArrayList object      |
        |                                |
        |  size = 3                      |
        |  elementData ------------------+------+
        +--------------------------------+      |
                                                | points to
                                                v
                              +--------------------------------+
                              |       Object[] elementData     |
                              |                                |
                              |  [0] -------- reference -------+----+
                              |  [1] -------- reference -------+--+ |
                              |  [2] -------- reference -------+-+| |
                              |  [3] -------- null               || |
                              |  [4] -------- null               || |
                              +--------------------------------+ || |
                                                                 || |
                     +-------------------------------------------+| |
                     |                 +-------------------------+| |
                     |                 |                          | |
                     v                 v                          v
              +-------------+   +-------------+            +-------------+
              | String      |   | String      |            | String      |
              | "bahadur"   |   | "roshna"    |            | "sohel"     |
              +-------------+   +-------------+            +-------------+
```

The example shows a **hypothetical capacity of 5** to make the unused
slots visible. Actual capacity depends on how the list was created and
how it has grown.

## 3. The two important `ArrayList` details

  -----------------------------------------------------------------------
  Field / detail                      Meaning
  ----------------------------------- -----------------------------------
  `size`                              Number of elements currently in the
                                      list

  `elementData`                       Reference to the internal
                                      `Object[]` backing array

  Capacity                            Number of slots in the backing
                                      array; represented by
                                      `elementData.length`
  -----------------------------------------------------------------------

**Important terminology:** Capacity is not necessarily a separate field.
It is the length of the backing array.

For example:

``` text
elementData:
+------+------+------+------+------+
| Ref  | Ref  | Ref  | null | null |
+------+------+------+------+------+
   0      1      2      3      4

size     = 3
capacity = 5
```

-   `size` is 3 because three elements have been added.
-   Capacity is 5 because the backing array has five slots.
-   The two unused slots do not count toward `size`.

## 4. Three levels of references

Remember this chain:

1.  `list` → reference to the `ArrayList` object.
2.  `elementData` → reference to the backing `Object[]` array.
3.  `elementData[i]` → reference to an element object, such as a
    `String`.

The `ArrayList` object does not contain the actual `String` objects
inside its own fields. Its backing array holds references to those
objects.

## 5. What does `list.get(0)` return?

``` java
String name = list.get(0);
```

`get(0)` returns the reference stored in the first backing-array slot.
The variable `name` now refers to the existing `"bahadur"` String
object; it does not create a new String object.

``` text
ArrayList backing array                 String object

[0] -----------------------------------> "bahadur"
                                          ^
                                          |
name ------------------------------------+
```

For this example:

``` java
System.out.println(name == list.get(0)); // true
```

Both references point to the same String object.

## 6. Contiguous array does not mean contiguous objects

When we say `ArrayList` uses a contiguous array, we mean:

-   The **array slots** are contiguous within the backing array.
-   Those slots contain references to objects.
-   The actual objects referenced by those slots do not have to be next
    to one another in heap memory.

This distinction is important when understanding Java references and JVM
memory.

## 7. Quick revision

-   Creating an `ArrayList` creates an `ArrayList` object.
-   The local variable stores a reference to that object.
-   The list maintains a backing `Object[]` array through `elementData`.
-   The backing array stores references to the actual elements.
-   `size` means the number of elements currently present.
-   Capacity means the number of slots available in the backing array
    (`elementData.length`).
-   Capacity can be greater than size.
-   `get(index)` returns the existing element reference; it does not
    normally create a copy of the element.

## 8. Knowledge check

Given:

``` java
ArrayList<String> names = new ArrayList<>();
names.add("bahadur");
names.add("roshna");
names.add("sohel");
```

1.  What does `names` reference?
2.  What does `elementData` reference?
3.  What is the difference between `size` and capacity?
4.  Does the backing array store the String objects themselves or
    references to them?
5.  Does `names.get(0)` create a new String object?
