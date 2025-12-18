package lab2;

import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

public class TestClass {

  @RunCount(3)
  private void privateMethod1(int arg) {
    System.out.println("privateMethod1 executed " + arg);
  }

  private void privateMethod2(double arg) {
    System.out.println("privateMethod2 executed " + arg);
  }

  @RunCount(2)
  protected void protectedMethod1(String arg) {
    System.out.println("protectedMethod1 executed" + arg);
  }

  @RunCount(4)
  protected void protectedMethod2(int arg1, double arg2) {
    System.out.println("protectedMethod2 executed " + arg1 + " " + arg2);
  }

  public void publicMethod1(int arg) {
    System.out.println("publicMethod1 executed " + arg);
  }

  @RunCount(4)
  public void publicMethod2(double arg) {
    System.out.println("publicMethod2 executed" + arg);
  }

  public static Object getDefaultPrimitiveValue(Class<?> type) {
    if (type.isArray()) return Array.newInstance(type.getComponentType(), 0);

    return switch (type.getName()) {
      case "byte" -> (byte) 0;
      case "char" -> '\u0000';
      case "short" -> (short) 0;
      case "int" -> 0;
      case "long" -> 0L;
      case "float" -> 0.0f;
      case "double" -> 0.0;
      case "boolean" -> false;
      default -> null;
    };
  }

  public static Object getDefaultObject(Class<?> type) {
    try {
      if (type.isPrimitive()) return getDefaultPrimitiveValue(type);
      var ctor = type.getDeclaredConstructor();
      ctor.setAccessible(true);
      return ctor.newInstance();
    } catch (Exception e) {
      return null;
    }
  }

  public static void runTests(Class<?> clazz) {
    try {
      Object obj = clazz.getDeclaredConstructor().newInstance();

      for (Method method : clazz.getDeclaredMethods()) {
        if (Modifier.isPublic(method.getModifiers())) continue;
        if (!method.isAnnotationPresent(RunCount.class)) continue;

        int times = method.getAnnotation(RunCount.class).value();
        Object[] params =
            Arrays.stream(method.getParameterTypes()).map(TestClass::getDefaultObject).toArray();

        method.setAccessible(true);
        for (int i = 0; i < times; i++) method.invoke(obj, params);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
