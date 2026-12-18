package graph;

import static org.junit.Assert.assertEquals;

import java.util.Collections;
import java.util.Map;

import org.junit.Test;

public class ConcreteVerticesGraphTest extends GraphInstanceTest {

    @Override
    public Graph<String> emptyInstance() {
        return new ConcreteVerticesGraph();
    }

    @Test
    public void testToStringEmpty() {
        assertEquals("[]", emptyInstance().toString());
    }

    @Test
    public void testToStringWithEdges() {
        Graph<String> graph = emptyInstance();
        graph.set("a", "b", 3);
        graph.set("a", "c", 1);
        assertEquals("[a -> {b=3, c=1}, b -> {}, c -> {}]", graph.toString());
    }

    @Test
    public void testVertexNewHasNoTargets() {
        Vertex v = new Vertex("a");
        assertEquals("a", v.getLabel());
        assertEquals(Collections.emptyMap(), v.getTargets());
    }

    @Test
    public void testVertexSetTarget() {
        Vertex v = new Vertex("a");
        assertEquals(0, v.setTarget("b", 2));
        assertEquals(2, v.setTarget("b", 5));
        assertEquals(Map.of("b", 5), v.getTargets());
        assertEquals(5, v.setTarget("b", 0));
        assertEquals(Collections.emptyMap(), v.getTargets());
    }

    @Test
    public void testVertexGetTargetsIsCopy() {
        Vertex v = new Vertex("a");
        v.setTarget("b", 1);
        v.getTargets().put("c", 2);
        assertEquals(Map.of("b", 1), v.getTargets());
    }

    @Test
    public void testVertexToString() {
        Vertex v = new Vertex("a");
        v.setTarget("b", 2);
        assertEquals("a -> {b=2}", v.toString());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testVertexNullLabel() {
        new Vertex(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testVertexNegativeWeight() {
        new Vertex("a").setTarget("b", -1);
    }
}
