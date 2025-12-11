import java.util.*;

public class Main {
    public static void main(String[] args) {
      
      System.out.println("michelly oliveira macedo");
      
      double nota1 = 8;
      double nota2 = 9;
      double nota3 = 7;
      double nota4 = 7.5;
      double nota5 = 9.5;
      double nota6 = 9;
      double nota7 = 8.5;
      double nota8 = 7;    
     
      double bimestre1 = (nota1+nota2)/2;
      System.out.println("A nota do primeiro bimestre é:" +bimestre1);
      double bimestre2 = (nota3+nota4)/2;
      System.out.println("A nota do segundo bimestre é:" +bimestre2);
      double bimestre3 = (nota5+nota6)/2;
      System.out.println("A nota do terceiro bimestre é:" +bimestre3);
      double bimestre4 = (nota7+nota8)/2;
      System.out.println("A nota do quarto bimestre é:" +bimestre4);
      
      double semestre1 = (bimestre1+bimestre2)/2;
      System.out.println("A nota do primeiro semestre é: "+semestre1);
      double semestre2 = (bimestre3+bimestre4)/2;
      System.out.println("A nota do segundo semestre é: " +semestre2);
      
      double mediaFinal = (semestre1+semestre2)/2;
      System.out.println("A nota final é: "+mediaFinal);
      
  }
}