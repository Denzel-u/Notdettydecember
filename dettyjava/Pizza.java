import java.util.Scanner; 
  public class Pizza {    
    public static void main(String[] args) {         
      Scanner input = new Scanner(System.in);        
      System.out.print("Enter number of people: ");         
      int people = input.nextInt();               
      System.out.print("Enter pizza type: ");         
      String pizzaType = input.nextLine().toLowerCase();          
      int slicesPerBox = 0;         
      int pricePerBox = 0;          
  switch (pizzaType) {             
    case "sapa size":                
      slicesPerBox = 4;                 
        pricePerBox = 2500;                 
        break;             
    case "small money":                 
      slicesPerBox = 6;                 
        pricePerBox = 2900;                 
        break;             
    case "big boys":                 
      slicesPerBox = 8;                 
        pricePerBox = 4000;                 
        break;             
    case "odogwu":                 
      slicesPerBox = 12;                
        pricePerBox = 5200;                 
        break;             
          default:                 
          System.out.println("Invalid pizza type");                
            return;         }         
      int boxes = (people + slicesPerBox - 1) / slicesPerBox;        
      int totalSlices = boxes * slicesPerBox;         
      int leftover = totalSlices - people;         
      int totalPrice = boxes * pricePerBox;         
        System.out.println("Number of boxes: " + boxes);         
        System.out.println("Leftover slices: " + leftover);         
        System.out.println("Total price: " + totalPrice);  
        
        }
      }
    
  
  
