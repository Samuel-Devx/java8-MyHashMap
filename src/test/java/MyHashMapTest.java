
import br.samukadev.customhashmap.MyHashMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyHashMapTest {

    private MyHashMap<String, Integer> map;

    @BeforeEach
    void setUp() {
        map = new MyHashMap<>();
    }

    @Test
    void shouldStartEmpty() {
        assertTrue(map.isEmpty());
        assertEquals(0, map.size());
    }

    @Test
    void shouldInsertAndRetrieveElement() {
        map.put("Java", 8);

        assertEquals(8, map.get("Java"));
        assertEquals(1, map.size());
        assertFalse(map.isEmpty());
    }

    @Test
    void shouldReturnNullWhenKeyDoesNotExist() {
        assertNull(map.get("Python"));
    }

    @Test
    void shouldUpdateValueWithoutIncreasingSize() {
        map.put("Java", 8);
        map.put("Java", 17);

        assertEquals(17, map.get("Java"));
        assertEquals(1, map.size());
    }

    @Test
    void shouldRemoveElement() {
        map.put("Java", 8);

        map.remove("Java");

        assertNull(map.get("Java"));
        assertEquals(0, map.size());
        assertTrue(map.isEmpty());
    }

    @Test
    void shouldNotChangeSizeWhenRemovingNonExistingKey() {
        map.put("Java", 8);

        map.remove("Python");

        assertEquals(1, map.size());
        assertEquals(8, map.get("Java"));
    }

    @Test
    void shouldHandleCollisions() {
        MyHashMap<CollisionKey, String> collisionMap =
                new MyHashMap<>();

        CollisionKey first = new CollisionKey("A");
        CollisionKey second = new CollisionKey("B");

        collisionMap.put(first, "Value A");
        collisionMap.put(second, "Value B");

        assertEquals("Value A", collisionMap.get(first));
        assertEquals("Value B", collisionMap.get(second));
        assertEquals(2, collisionMap.size());
    }

    @Test
    void shouldRemoveFirstNodeFromCollisionChain() {
        MyHashMap<CollisionKey, String> collisionMap =
                new MyHashMap<>();

        CollisionKey first = new CollisionKey("A");
        CollisionKey second = new CollisionKey("B");

        collisionMap.put(first, "Value A");
        collisionMap.put(second, "Value B");

        collisionMap.remove(first);

        assertNull(collisionMap.get(first));
        assertEquals("Value B", collisionMap.get(second));
        assertEquals(1, collisionMap.size());
    }

    @Test
    void shouldRemoveLastNodeFromCollisionChain() {
        MyHashMap<CollisionKey, String> collisionMap =
                new MyHashMap<>();

        CollisionKey first = new CollisionKey("A");
        CollisionKey second = new CollisionKey("B");
        CollisionKey third = new CollisionKey("C");

        collisionMap.put(first, "Value A");
        collisionMap.put(second, "Value B");
        collisionMap.put(third, "Value C");

        collisionMap.remove(third);

        assertNull(collisionMap.get(third));
        assertEquals("Value A", collisionMap.get(first));
        assertEquals("Value B", collisionMap.get(second));
        assertEquals(2, collisionMap.size());
    }

    private static class CollisionKey {

        private final String id;

        CollisionKey(String id) {
            this.id = id;
        }

        @Override
        public int hashCode() {
            return 1;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }

            if (!(obj instanceof CollisionKey)) {
                return false;
            }

            CollisionKey other = (CollisionKey) obj;
            return id.equals(other.id);
        }
    }
}
