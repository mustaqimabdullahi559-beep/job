public class main {

        public static void main(String[] args) {

            CIRCULARQUEUE q = new CIRCULARQUEUE();

            System.out.println("PRINT JOB QUEUE SYSTEM");

            // 1. Initial Status
            System.out.println("\n1. Initial Status");

            System.out.println("Empty: " + q.isEmpty());
            System.out.println("Full: " + q.isFull());
            System.out.println("Size: " + q.size());

            // 2. Add Jobs
            System.out.println("\n2. Adding Jobs");

            q.enqueue(new JOB("J01", "Ahmed", "File1.pdf", 5));
            q.enqueue(new JOB("J02", "Amina", "File2.docx", 3));
            q.enqueue(new JOB("J03", "Ali", "File3.pdf", 7));
            q.enqueue(new JOB("J04", "Hodan", "File4.docx", 4));

            q.displayAll();

            // 3. Process Jobs
            System.out.println("\n3. Processing Jobs");

            q.dequeue();
            q.dequeue();

            // 4. Add More Jobs
            System.out.println("\n4. Adding More Jobs");

            q.enqueue(new JOB("J05", "Omar", "File5.pdf", 6));
            q.enqueue(new JOB("J06", "Maryan", "File6.docx", 8));

            q.displayAll();
            q.showStorage();

            // 5. Check Queue
            System.out.println("\n5. Queue Information");

            System.out.println("Size: " + q.size());
            System.out.println("Empty: " + q.isEmpty());
            System.out.println("Full: " + q.isFull());

            // 6. Expand Capacity
            System.out.println("\n6. Testing Capacity");

            q.enqueue(new JOB("J07", "Hassan", "File7.pdf", 2));

            q.displayAll();
            q.showStorage();

            // 7. Process Another Job
            System.out.println("\n7. Processing Next Job");

            q.dequeue();

            // 8. Display Remaining Jobs
            System.out.println("\n8. Remaining Jobs");

            q.displayAll();

            // 9. Reset Queue
            System.out.println("\n9. Reset Queue");

            q.reset();

            System.out.println("Size: " + q.size());
            System.out.println("Empty: " + q.isEmpty());

            System.out.println("\nProgram Finished");
        }
    }

