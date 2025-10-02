package tamascope;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class CalcuratorTest {

  @Test
  public void getCuspTest() {
    String expect = "{\"cusp\":[182.601871,209.782710,240.300507,272.855608,305.381928,335.755693,2.601871,29.782710,60.300507,92.855608,125.381928,155.755693],\"asc\":182.601871,\"mc\":92.855608,\"armc\":93.112054,\"vertex\":8.868794}";
    String result = Calcurator.getCusp(1987,2,5,21,12,9,135,35,80);
    System.out.println(result);
    assertEquals(expect, result);
  }
}