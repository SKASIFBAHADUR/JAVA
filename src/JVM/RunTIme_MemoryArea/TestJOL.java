package JVM.RunTIme_MemoryArea;

import org.openjdk.jol.info.ClassLayout;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

class Student {
    int age = 22;
}

    public class TestJOL {

        public static void main(String[] args)      throws InterruptedException {


            ReferenceQueue<Student> queue = new ReferenceQueue<>();

            Student s1 = new Student();

            WeakReference<Student> weakRef =
                    new WeakReference<>(s1, queue);

            System.out.println("Before null: " + weakRef.get());

            s1 = null;

            System.out.println("After null: " + weakRef.get());

            System.gc();

            // Wait briefly for collection notification
            for (int i = 0; i < 50; i++) {

                if (queue.poll() != null) {
                    System.out.println("Student object was collected!");
                    break;
                }

                Thread.sleep(100);
            }

            System.out.println("Weak reference: " + weakRef.get());
        }
    }

