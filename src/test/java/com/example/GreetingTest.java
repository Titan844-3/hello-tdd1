import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
class GreetingTest {
    @Test
    void testHelloBasic() {
// โค้ดจะแดงเถือก เพราะ Greeting ยงัไมม่ ี
        Greeting greeting = new Greeting();
        String result = greeting.sayHello("World");
        assertEquals("Hello, World", result);
    }

}
