package graph;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ConcreteEdgesGraphTest extends GraphInstanceTest {

    @Override
    public Graph<String> emptyInstance() {
        return new ConcreteEdgesGraph();
    }

    @Test
    public void testToStringEmpty() {
        assertEquals("vertices [], edges []", emptyInstance().toString());
    }

    @Test
    public void testToStringWithEdges() {
        Graph<String> graph = emptyInstance();
        graph.set("a", "b", 3);
        graph.add("c");
        assertEquals("vertices [a, b, c], edges [a -> b (3)]", graph.toString());
    }

    @Test
    public void testEdgeGetters() {
        Edge edge = new Edge("a", "b", 4);
        assertEquals("a", edge.getSource());
        assertEquals("b", edge.getTarget());
        assertEquals(4, edge.getWeight());
    }

    @Test
    public void testEdgeToString() {
        assertEquals("a -> b (4)", new Edge("a", "b", 4).toString());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEdgeNullSource() {
        new Edge(null, "b", 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEdgeNullTarget() {
        new Edge("a", null, 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEdgeNegativeWeight() {
        new Edge("a", "b", -1);
    }
}
