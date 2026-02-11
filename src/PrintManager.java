public class PrintManager {
   
   public static void main(String[] args) {
      
      PrintService service = new PrintService();
      
      service.submitJob(new PrintJob("Juan", 5, 'M'));
      service.submitJob(new PrintJob("Ana", 2, 'H'));
      service.submitJob(new PrintJob("Luis", 10, 'L'));
      service.submitJob(new PrintJob("Carlos", 3, 'H'));
      service.submitJob(new PrintJob("Maria", 4, 'M'));
      
      service.processAll();
   }
}
