public class Queue {
   
   private Nodo front;
   private Nodo rear;
   
   public Queue() {
      front = null;
      rear = null;
   }
   
   public void enqueue(PrintJob job) {
      Nodo newNodo = new Nodo(job);
      
      if (rear == null) {
         front = newNodo;
         rear = newNodo;
      } else {
         rear.next = newNodo;
         rear = newNodo;
      }
   }
   
   public PrintJob dequeue() {
      if (isEmpty()) {
         return null;
      }
      
      PrintJob job = front.data;
      front = front.next;
      
      if (front == null) {
         rear = null;
      }
      
      return job;
   }
   
   public boolean isEmpty() {
      return front == null;
   }
}
