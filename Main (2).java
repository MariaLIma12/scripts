import java.util.*;

public class Main{
  public static void main (String[] args) {
      double nota1 = 10;
      double nota2 = 10;
      double nota3 = 10;
      double nota4 = 10;
      double nota5 = 10;
      double nota6 = 10;
      double nota7 = 10;
      double nota8 = 10;
      
      double bimestre1 = (nota1+nota2)/2;
      System.out.println("maria eduarda lima de sousa");
      
      System.out.println("a nota do primeiro bimestre é:"+bimestre1);
      
      double bimestre2= (nota3+nota4)/2;

      System.out.println("a nota do segundo bimestre é:"+bimestre2);
       double bimestre3= (nota5+nota6)/2;

      System.out.println("a nota do terceiro bimestre é:"+bimestre3);
       double bimestre4= (nota7+nota8)/2;

      System.out.println("a nota do quarto bimestre é:"+bimestre4);
  
      double semestre = (nota1+nota2+nota3+nota4)/4;
      System.out.println("a nota do primeiro semestre é:"+semestre);
      double semestre2 =(nota5+nota6+nota7+nota8)/4;
      
      System.out.println("a nota do primeiro semestre é:"+semestre);
      double mediafinal = (semestre+semestre2)/2;
      
      System.out.println("a nota final é: "+mediafinal);
  }
}