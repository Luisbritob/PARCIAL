public class PrintQueue {
   
   private Queue high;
   private Queue medium;
   private Queue low;
   
   public PrintQueue() {
      high = new Queue();
      medium = new Queue();
      low = new Queue();
   }
   
   public void enqueue(PrintJob job) {
      if (job.priority == 'H') {
         high.enqueue(job);
      } else if (job.priority == 'L') {
         low.enqueue(job);
      } else {
         medium.enqueue(job);
      }
   }
   
   public PrintJob dequeue() {
      if (!high.isEmpty()) {
         return high.dequeue();
      }
      if (!medium.isEmpty()) {
         return medium.dequeue();
      }
      if (!low.isEmpty()) {
         return low.dequeue();
      }
      return null;
   }
   
   public boolean isEmpty() {
      return high.isEmpty() && medium.isEmpty() && low.isEmpty();
   }
}
