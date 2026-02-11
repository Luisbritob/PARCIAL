public class PrintService {
   
   private PrintQueue queue;
   
   public PrintService() {
      queue = new PrintQueue();
   }
   
   public void submitJob(PrintJob job) {
      queue.enqueue(job);
   }
   
   public void processNext() {
      PrintJob job = queue.dequeue();
      if (job != null) {
         System.out.println(job.user + " ( " + job.pages + " paginas, prioridad " + job.priority + " ) ");
      }
   }
   
   public void processAll() {
      while (!queue.isEmpty()) {
         processNext();
      }
   }
}
