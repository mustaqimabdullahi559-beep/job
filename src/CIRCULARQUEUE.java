public class CIRCULARQUEUE {


    JOB[] queue;

        public int front;
        public int rear;
        public int count;
        public int capacity;

        // Constructor
        public CIRCULARQUEUE() {

            capacity = 4;
            queue = new JOB[capacity];

            front = 0;
            rear = -1;
            count = 0;
        }

        // Check Empty
        public boolean isEmpty() {
            return count == 0;
        }

        // Check Full
        public boolean isFull() {
            return count == capacity;
        }

        // Queue Size
        public int size() {
            return count;
        }

        // Add Job
        public void enqueue(JOB newJob) {

            if (newJob == null ||
                    newJob.jobID == null ||
                    newJob.jobID.trim().isEmpty() ||
                    newJob.studentName == null ||
                    newJob.studentName.trim().isEmpty() ||
                    newJob.documentName == null ||
                    newJob.documentName.trim().isEmpty() ||
                    newJob.pages <= 0) {

                System.out.println("Invalid Job!");
                return;
            }

            // Check Duplicate ID
            for (int i = 0; i < count; i++) {

                int index = (front + i) % capacity;

                if (queue[index].jobID.equalsIgnoreCase(newJob.jobID)) {
                    System.out.println("Duplicate Job ID!");
                    return;
                }
            }

            // Expand if Full
            if (isFull()) {
                expandCapacity();
            }

            rear = (rear + 1) % capacity;
            queue[rear] = newJob;
            count++;

            System.out.println("Job Added: " + newJob.jobID);
        }

        // Remove Job
        public JOB dequeue() {

            if (isEmpty()) {
                System.out.println("Queue is Empty!");
                return null;
            }

            JOB removed = queue[front];

            queue[front] = null;
            front = (front + 1) % capacity;
            count--;

            if (count == 0) {
                front = 0;
                rear = -1;
            }

            System.out.println("Job Processed: " + removed.jobID);

            return removed;
        }

        // Display All Jobs
        public void displayAll() {

            if (isEmpty()) {
                System.out.println("Queue is Empty!");
                return;
            }

            System.out.println("\n--- ALL PRINT JOBS ---");

            for (int i = 0; i < count; i++) {

                int index = (front + i) % capacity;

                queue[index].displayJob();
                System.out.println("--------------------");
            }
        }

        // Expand Capacity
        public void expandCapacity() {

            int oldCapacity = capacity;
            int newCapacity = capacity * 2;

            JOB[] newQueue = new JOB[newCapacity];

            for (int i = 0; i < count; i++) {

                int index = (front + i) % capacity;
                newQueue[i] = queue[index];
            }

            queue = newQueue;
            capacity = newCapacity;

            front = 0;
            rear = count - 1;

            System.out.println("Old Capacity: " + oldCapacity);
            System.out.println("New Capacity: " + capacity);
        }

        // Reset Queue
        public void reset() {

            queue = new JOB[capacity];

            front = 0;
            rear = -1;
            count = 0;

            System.out.println("Queue Reset Successfully!");
        }

        // Display Circular Array
        public void showStorage() {

            System.out.println("\n--- QUEUE STORAGE ---");

            for (int i = 0; i < capacity; i++) {

                if (queue[i] == null) {
                    System.out.println("Index " + i + ": Empty");
                } else {
                    System.out.println("Index " + i + ": " + queue[i].jobID);
                }
            }

            System.out.println("Front: " + front);
            System.out.println("Rear: " + rear);
            System.out.println("Capacity: " + capacity);
        }
    }

