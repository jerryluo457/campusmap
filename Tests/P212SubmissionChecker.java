import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.NoSuchElementException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * This class extends the HashtableMap class to run submission checks on it.
 */
public class P212SubmissionChecker extends HashtableMap<Integer, Integer> {

  /**
   * Checks if hashtable resizes as expected.
   */
  @Test
  public void testTableResize() {
    HashtableMap<String, String> map = new HashtableMap<>(8);
    map.put("a", "1");
    map.put("b", "2");
    map.put("c", "3");
    map.put("d", "4");
    map.put("e", "5");
    map.put("f", "6");

    // check capacity before resizing
    Assertions.assertEquals(8, map.getCapacity());   
 
    map.put("g", "7");

    // check capacity after resizing
    Assertions.assertEquals(16, map.getCapacity());
  }

  /**
   * Tests putting duplicate "a" keys into the HashtableMap and checks for IllegalArgumentExceptions
   * after the first insertion. Then checkes if calling get("a") returns the first value inserted.
   */
  @Test
  public void testDuplicateInsertions() {
    HashtableMap<String, Integer> map = new HashtableMap<>();
    map.put("a", 6);
    Assertions.assertThrows(
           IllegalArgumentException.class,
           () -> map.put("a", 7)
    );
    Assertions.assertThrows(
           IllegalArgumentException.class,
           () -> map.put("a", 8)
    );
    Assertions.assertEquals(6, map.get("a"));
  }
 
  /**
   * Tests the get method on a small HashtableMap with keys 1, 2, and 3.
   */
  @Test
  public void testGetOnSmallMap123() {
    HashtableMap<Integer, String> map = new HashtableMap<>();
    map.put(1, "one");
    map.put(2, "two");
    map.put(3, "three");
    Assertions.assertEquals("two", map.get(2));
  }

  //TESTS FOR PROJECT, WRITTEN BY ME (STUDENT)


  /**
   * Tests the put and containskey method
   */
  @Test
    public void test1(){
      HashtableMap<String, Integer> testHash = new HashtableMap();

      //NOTE about pPUTUT
      // * Adds a new key,value pair/mapping to this collection.It is ok that the value is null.
      //  * @param key the key of the key,value pair
      //  * @param value the value that key maps to
      //  * @throws IllegalArgumentException if key already maps to a value
      //  * @throws NullPointerException if key is null

      //try adding a few values
      testHash.put("Jerry", 0604);
      testHash.put("Bryan", 0524);
      testHash.put("Matthew", 0206);
      testHash.put("Aidan", 0415);
      testHash.put("Alien x80", null); //NULL OK

      //NOW CHECK ITS FUNCTIONALITY: Jerry, Bryan, Matthew, Aidan, and Alien x80 should all in the hash, while anything
      //else should NOT
      if (!testHash.containsKey("Jerry")){
        Assertions.fail("test1");
      }
      
      if (!testHash.containsKey("Bryan")){
        Assertions.fail("test1");
      }

      if (!testHash.containsKey("Matthew")){
        Assertions.fail("test1");
      }

      if (!testHash.containsKey("Aidan")){
        Assertions.fail("test1");
      }

      if (!testHash.containsKey("Alien x80")){
        Assertions.fail("test1");
      }

      //NOW TESTING NON-EXISTENT ELEMENTS, SHOULD RETURN FALSE
      if (testHash.containsKey("jerbear")){
        Assertions.fail("test1");
      }

      if (testHash.containsKey("jurassicrobot")){
        Assertions.fail("test1");
      }
      

      //throws IllegalArgumentException if key already maps to value
      Assertions.assertThrows(IllegalArgumentException.class, () -> {
        testHash.put("Matthew", null);
      });


      //lastly test whether or not put throws NullPointerException upon null input
      Assertions.assertThrows(NullPointerException.class, () -> {
        testHash.put(null, null);
      });
      
      // try{
      //   testHash.put(null, null);
      // }catch (NullPointerException e){
      //   return;
      // }catch (Exception e){
      //   Assertions.fail("NPE not thrown");
      // }
      // Assertions.fail("NPE not thrown");
    }

  /**
   * Tests the get method
   */
  @Test
    public void test2(){
        HashtableMap<String, String> testHash = new HashtableMap();

        //NOTE
      
        //  * Retrieves the specific value that a key maps to.
        //  * @param key the key to look up
        //  * @return the value that key maps to
        //  * @throws NoSuchElementException when key is not stored in this
        //  *         collection

      //try adding a few values
      testHash.put("USA", "Greatest country in the world");
      testHash.put("Israel", "Our best ally");
      testHash.put("UK", "Great room for improvement");
      testHash.put("Poland", "Greatest potential");
      testHash.put("Russia", "Greatest enemy"); 

      //NOW CHECK ITS FUNCTIONALITY, check values
      if (!testHash.get("USA").equals("Greatest country in the world")){
        Assertions.fail("test2");
      }
      
      if (!testHash.get("Israel").equals("Our best ally")){
        Assertions.fail("test2");
      }

      if (!testHash.get("UK").equals("Great room for improvement")){
        Assertions.fail("test2");
      }

      if (!testHash.get("Poland").equals("Greatest potential")){
        Assertions.fail("test2");
      }

      if (!testHash.get("Russia").equals("Greatest enemy")){
        Assertions.fail("test2");
      }

      //lastly test for nonexistent values, should throw NoSuchElementException
      Assertions.assertThrows(NoSuchElementException.class, () -> {
        testHash.get("VoodooLand");
      });

    }

  /**
   * Tests the remove, clear, and getSize methods
   */
  @Test
    public void test3(){
      HashtableMap<String, String> testHash = new HashtableMap();

      //REMOVE
      //  * Remove the mapping for a key from this collection.
      //  * @param key the key whose mapping to remove
      //  * @return the value that the removed key mapped to
      //  * @throws NoSuchElementException when key is not stored in this
      //  *         collection
      
      //try adding a few values
      testHash.put("Florida", "Lived in");
      testHash.put("Wisconsin", "Lived in");
      testHash.put("California", "Been to multiple times");
      testHash.put("New York", "Been to multiple times");
      testHash.put("Georgia", "Transited through");

      //try removing, size should decrement
      testHash.remove("Georgia");
      if (testHash.getSize() != 4){
        Assertions.fail("test 3");
      } 

      //try getting Georgia, should throw exception
      Assertions.assertThrows(NoSuchElementException.class, () -> {
        testHash.get("Georgia");
      });

      //CLEAR
      // * Removes all key,value pairs from this collection.
      testHash.clear();

      //size should be 0
      if (testHash.getSize() != 0){
        Assertions.fail("test 3");
      } 

      //try getting Florida, should throw exception
      Assertions.assertThrows(NoSuchElementException.class, () -> {
        testHash.get("Florida");
      });

      //must NOT throw any errors, as it must receive new elements
      testHash.put("Hi", null);

    }

  /**
   * Tests the getCapacity method
   */
  @Test
    public void test4(){
      HashtableMap<Integer, Integer> testHash1 = new HashtableMap();
      HashtableMap<Integer, Integer> testHash2 = new HashtableMap(4);
      HashtableMap<Integer, Integer> testHash3 = new HashtableMap(32);
      HashtableMap<Integer, Integer> testHash4 = new HashtableMap(128);
      HashtableMap<Integer, Integer> testHash5 = new HashtableMap(256);

      if (testHash1.getCapacity() != 64) {
        Assertions.fail("test4-1");
      }

      if (testHash2.getCapacity() != 4) {
        Assertions.fail("test4-2");
      }

      if (testHash3.getCapacity() != 32) {
        Assertions.fail("test4-3");
      }

      if (testHash4.getCapacity() != 128) {
        Assertions.fail("test4-4");
      }

      if (testHash5.getCapacity() != 256) {
        Assertions.fail("test4-5");
      }
    }

    @Test
    /**
     * Comprehensive test testing all functionalities including resizing using presidents attatched to a number
     */
    public void test5() {
        HashtableMap<String, Integer> map = new HashtableMap<>(5);

       //checking init size
        Assertions.assertEquals(0, map.getSize(), "test5");
        Assertions.assertEquals(5, map.getCapacity(), "test5");

        //add presidents and assign them some value
        map.put("Washington", 1);
        map.put("Adams", 2);
        map.put("Jefferson", 3);
        Assertions.assertEquals(3, map.getSize(), "test5");

        // verify values
        Assertions.assertEquals(1, map.get("Washington"));
        Assertions.assertEquals(2, map.get("Adams"));
        Assertions.assertEquals(3, map.get("Jefferson"));

        // test containsKey
        Assertions.assertTrue(map.containsKey("Adams"), "test5");
        Assertions.assertFalse(map.containsKey("Trump"), "test5");

        // insert duplicate key -- should throw exception
        Assertions.assertThrows(IllegalArgumentException.class,
            () -> map.put("Adams", 99));

        // insert null key - throws exception
        Assertions.assertThrows(NullPointerException.class,
            () -> map.put(null, 100));

        // removes a key
        int removed = map.remove("Adams");
        Assertions.assertEquals(2, removed, "test5");
        Assertions.assertEquals(2, map.getSize(), "test5");
        Assertions.assertFalse(map.containsKey("Adams"));

        // remove key not present - throws exception
        Assertions.assertThrows(NoSuchElementException.class,
            () -> map.remove("Adams"));

        // get key not present - throws exception
        Assertions.assertThrows(NoSuchElementException.class,
            () -> map.get("Adams"));

        // test resizing
        map.put("Reagan",       4);  // size = 3
        map.put("Hoover", 5);  // size = 4 -> 4/5 = 0.8 -> double capacity from 5 to 10

        // verify resizing
        Assertions.assertEquals(10, map.getCapacity(),
            "test5");

        // verify every element exists after rehash
        Assertions.assertEquals(1, map.get("Washington"));
        Assertions.assertEquals(3, map.get("Jefferson"));
        Assertions.assertEquals(4, map.get("Reagan"));
        Assertions.assertEquals(5, map.get("Hoover"));
        Assertions.assertEquals(4, map.getSize(), "test5");

        // clear table and verify everything is gone
        map.clear();
        Assertions.assertEquals(0, map.getSize(), "test5");
        Assertions.assertFalse(map.containsKey("Washington"));
        Assertions.assertFalse(map.containsKey("Jefferson"));
        Assertions.assertFalse(map.containsKey("Hoover"));
        Assertions.assertEquals(10, map.getCapacity(),
            "test5");
    }
  
}
