package graph;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

import org.junit.Test;

public abstract class GraphInstanceTest {

    public abstract Graph<String> emptyInstance();

    @Test(expected = AssertionError.class)
    public void testAssertionsEnabled() {
        assert false;
    }

    @Test
    public void testInitialVerticesEmpty() {
        assertEquals("expected new graph to have no vertices",
                Collections.emptySet(), emptyInstance().vertices());
    }

    @Test
    public void testAddNewVertex() {
        Graph<String> graph = emptyInstance();
        assertTrue(graph.add("a"));
        assertEquals(Set.of("a"), graph.vertices());
    }

    @Test
    public void testAddDuplicateVertex() {
        Graph<String> graph = emptyInstance();
        graph.add("a");
        assertFalse(graph.add("a"));
        assertEquals(Set.of("a"), graph.vertices());
    }

    @Test
    public void testAddManyVertices() {
        Graph<String> graph = emptyInstance();
        graph.add("a");
        graph.add("b");
        graph.add("c");
        assertEquals(Set.of("a", "b", "c"), graph.vertices());
    }

    @Test
    public void testSetNewEdgeAddsVertices() {
        Graph<String> graph = emptyInstance();
        assertEquals(0, graph.set("a", "b", 5));
        assertEquals(Set.of("a", "b"), graph.vertices());
        assertEquals(Map.of("b", 5), graph.targets("a"));
        assertEquals(Map.of("a", 5), graph.sources("b"));
    }

    @Test
    public void testSetUpdatesWeight() {
        Graph<String> graph = emptyInstance();
        graph.set("a", "b", 5);
        assertEquals(5, graph.set("a", "b", 7));
        assertEquals(Map.of("b", 7), graph.targets("a"));
    }

    @Test
    public void testSetZeroRemovesEdge() {
        Graph<String> graph = emptyInstance();
        graph.set("a", "b", 5);
        assertEquals(5, graph.set("a", "b", 0));
        assertEquals(Collections.emptyMap(), graph.targets("a"));
        assertEquals(Set.of("a", "b"), graph.vertices());
    }

    @Test
    public void testSetZeroWithoutEdge() {
        Graph<String> graph = emptyInstance();
        assertEquals(0, graph.set("a", "b", 0));
        assertEquals(Collections.emptySet(), graph.vertices());
    }

    @Test
    public void testSetSelfLoop() {
        Graph<String> graph = emptyInstance();
        graph.set("a", "a", 2);
        assertEquals(Set.of("a"), graph.vertices());
        assertEquals(Map.of("a", 2), graph.targets("a"));
        assertEquals(Map.of("a", 2), graph.sources("a"));
    }

    @Test
    public void testSetOppositeDirections() {
        Graph<String> graph = emptyInstance();
        graph.set("a", "b", 1);
        graph.set("b", "a", 2);
        assertEquals(Map.of("b", 1), graph.targets("a"));
        assertEquals(Map.of("a", 2), graph.targets("b"));
    }

    @Test
    public void testRemoveMissingVertex() {
        Graph<String> graph = emptyInstance();
        graph.add("a");
        assertFalse(graph.remove("x"));
        assertEquals(Set.of("a"), graph.vertices());
    }

    @Test
    public void testRemoveIsolatedVertex() {
        Graph<String> graph = emptyInstance();
        graph.add("a");
        graph.add("b");
        assertTrue(graph.remove("a"));
        assertEquals(Set.of("b"), graph.vertices());
    }

    @Test
    public void testRemoveVertexRemovesItsEdges() {
        Graph<String> graph = emptyInstance();
        graph.set("a", "b", 1);
        graph.set("c", "a", 2);
        graph.set("b", "c", 3);
        assertTrue(graph.remove("a"));
        assertEquals(Set.of("b", "c"), graph.vertices());
        assertEquals(Collections.emptyMap(), graph.sources("b"));
        assertEquals(Collections.emptyMap(), graph.targets("c"));
        assertEquals(Map.of("c", 3), graph.targets("b"));
    }

    @Test
    public void testSourcesAndTargetsMany() {
        Graph<String> graph = emptyInstance();
        graph.set("a", "c", 1);
        graph.set("b", "c", 2);
        graph.set("c", "d", 3);
        graph.set("c", "e", 4);
        assertEquals(Map.of("a", 1, "b", 2), graph.sources("c"));
        assertEquals(Map.of("d", 3, "e", 4), graph.targets("c"));
    }

    @Test
    public void testSourcesAndTargetsMissingVertex() {
        Graph<String> graph = emptyInstance();
        graph.set("a", "b", 1);
        assertEquals(Collections.emptyMap(), graph.sources("x"));
        assertEquals(Collections.emptyMap(), graph.targets("x"));
    }

    @Test
    public void testVerticesDoesNotExposeRep() {
        Graph<String> graph = emptyInstance();
        graph.add("a");
        try {
            graph.vertices().add("b");
        } catch (UnsupportedOperationException e) {
        }
        assertEquals(Set.of("a"), graph.vertices());
    }

    @Test
    public void testTargetsDoesNotExposeRep() {
        Graph<String> graph = emptyInstance();
        graph.set("a", "b", 1);
        try {
            graph.targets("a").put("c", 9);
            graph.sources("b").clear();
        } catch (UnsupportedOperationException e) {
        }
        assertEquals(Map.of("b", 1), graph.targets("a"));
        assertEquals(Map.of("a", 1), graph.sources("b"));
    }
}
