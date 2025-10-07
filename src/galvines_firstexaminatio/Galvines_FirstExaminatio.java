
package galvines_firstexaminatio;

import java.util.Scanner;

public class Galvines_FirstExaminatio {
 
   
    public static void main(String[] args) {
       Scanner src = new Scanner(System.in);
        String choice;
        String fname;
        String lName;
        String address;
        String gender;
        int lvl;
        double gwa;
        String remarks;
        
        
              System.out.println(" BANBAN NATIONAL HIGH SCHOOL ");
              System.out.println(" ENROLL ");
              System.out.println(" FIRST NAME: ");
              fname = src.nextLine();
              
              System.out.println(" LAST NAME: ");
              lName = src.nextLine();
              
              System.out.println(" ADDRESS: ");
              address = src.nextLine();
              
              System.out.println(" GENDER: ");
              gender = src.nextLine();
              
              System.out.println(" GRADE LEVEL: ");
              lvl = src.nextInt();          
            
              System.out.println(" GWA: ");
              gwa = src.nextDouble();
              
              if(gwa >=75){
                  remarks = "PASSED";
              }else{
                  remarks = "FAILED";
              }
              
          
         System.out.println(" STUDENT RECORDS");
              System.out.println(" FULL NAME: "+fname+lName);
              System.out.println(" ADDRESS:"+address);
              System.out.println(" GRADE LEVEL"+lvl);
              System.out.println(" GENDER: "+gender);
              System.out.println(" GWA: "+gwa);
              System.out.println(" REMARKS:"+remarks);

        
    
}
}
