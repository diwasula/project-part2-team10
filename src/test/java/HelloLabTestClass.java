import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;



public class  HelloLabTestClass {

    @Test
   public void testHelloLab()
   {
     PrintStream originalOut = System.out;
     ByteArrayOutputStream bos = new ByteArrayOutputStream();
     System.setOut(new PrintStream(bos));

     // action
     HelloWorldLab.main(null);

     // assertion
     assertEquals("Hi IT214 Lab.", bos.toString());

     // undo the binding in System
     System.setOut(originalOut);
   }

 
}
