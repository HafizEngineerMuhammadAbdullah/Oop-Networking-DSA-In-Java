import java.security.SecureRandom;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;


// One of the challenges of multithreaded programming is spotting the errors—they may occur so infrequently and unpredictably
// that a broken program does not produce incorrect results during testing, creating the illusion that
// the program is correct.
// Manages an array that is shared between multiple threads.
// This example demonstrates thread-unsafe shared access.
// failure to synchronize access to shared mutable data.
class SimpleArray {
    private static final SecureRandom generator = new SecureRandom();

    private final int[] array;
    private int writeIndex = 0;

    public SimpleArray(int size) {
        array = new int[size];
    }

    // Adds a value to the next available array position.
    public void add(int value) {
        int position = writeIndex;

        try {
            // Pause briefly to allow threads to run concurrently.
            Thread.sleep(generator.nextInt(500));//emphasize the unpredictability of thread scheduling 
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }

        array[position] = value;
        System.out.printf("%s wrote %2d to element %d.%n",
                Thread.currentThread().getName(), value, position);

        ++writeIndex;
        System.out.printf("Next write index: %d%n", writeIndex);
    }

    @Override
    public String toString() {
        return Arrays.toString(array);
    }
}

// Runnable that writes a set of integer values into a shared array.
class ArrayWriter implements Runnable {
    private final SimpleArray sharedSimpleArray;
    private final int startValue;

    public ArrayWriter(int value, SimpleArray array) {
        startValue = value;
        sharedSimpleArray = array;
    }

    @Override
    public void run() {
        for (int i = startValue; i < startValue + 3; i++) {
            sharedSimpleArray.add(i);
        }
    }
}

// Executes two tasks that write to the same SimpleArray.
public class SharedArrayTest {
    public static void main(String[] args) {
        SimpleArray sharedSimpleArray = new SimpleArray(6);

        ArrayWriter writer1 = new ArrayWriter(1, sharedSimpleArray);
        ArrayWriter writer2 = new ArrayWriter(11, sharedSimpleArray);

        ExecutorService executorService = Executors.newCachedThreadPool();
        executorService.execute(writer1);
        executorService.execute(writer2);
        executorService.shutdown();

        try {
            boolean tasksEnded =
                    executorService.awaitTermination(1, TimeUnit.MINUTES);

            if (tasksEnded) {
                System.out.printf("%nContents of SimpleArray:%n");
                System.out.println(sharedSimpleArray);
            } else {
                System.out.println(
                        "Timed out while waiting for tasks to finish.");
            }
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            System.out.println("Waiting for tasks was interrupted.");
        }
    }
}





