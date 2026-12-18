package graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class ConcreteVerticesGraph implements Graph<String> {

    private final List<Vertex> vertices = new ArrayList<>();

    public ConcreteVerticesGraph() {
        checkRep();
    }

    private void checkRep() {
        assert vertices != null;
        Set<String> labels = new HashSet<>();
        for (Vertex v : vertices) {
            assert labels.add(v.getLabel());
        }
        for (Vertex v : vertices) {
            assert labels.containsAll(v.getTargets().keySet());
        }
    }

    private Vertex find(String label) {
        for (Vertex v : vertices) {
            if (v.getLabel().equals(label)) {
                return v;
            }
        }
        return null;
    }

    @Override
    public boolean add(String vertex) {
        if (find(vertex) != null) {
            return false;
        }
        vertices.add(new Vertex(vertex));
        checkRep();
        return true;
    }

    @Override
    public int set(String source, String target, int weight) {
        if (weight < 0) {
            throw new IllegalArgumentException("weight must be nonnegative");
        }
        if (weight > 0) {
            add(source);
            add(target);
        }
        Vertex from = find(source);
        int previous = from == null ? 0 : from.setTarget(target, weight);
        checkRep();
        return previous;
    }

    @Override
    public boolean remove(String vertex) {
        Vertex v = find(vertex);
        if (v == null) {
            return false;
        }
        vertices.remove(v);
        for (Vertex other : vertices) {
            other.setTarget(vertex, 0);
        }
        checkRep();
        return true;
    }

    @Override
    public Set<String> vertices() {
        Set<String> labels = new HashSet<>();
        for (Vertex v : vertices) {
            labels.add(v.getLabel());
        }
        return Collections.unmodifiableSet(labels);
    }

    @Override
    public Map<String, Integer> sources(String target) {
        Map<String, Integer> result = new HashMap<>();
        for (Vertex v : vertices) {
            Integer weight = v.getTargets().get(target);
            if (weight != null) {
                result.put(v.getLabel(), weight);
            }
        }
        return result;
    }

    @Override
    public Map<String, Integer> targets(String source) {
        Vertex v = find(source);
        return v == null ? new HashMap<>() : v.getTargets();
    }

    @Override
    public String toString() {
        return vertices.toString();
    }
}

class Vertex {

    private final String label;
    private final Map<String, Integer> targets = new TreeMap<>();

    public Vertex(String label) {
        if (label == null) {
            throw new IllegalArgumentException("label must not be null");
        }
        this.label = label;
        checkRep();
    }

    private void checkRep() {
        assert label != null;
        for (int weight : targets.values()) {
            assert weight > 0;
        }
    }

    public String getLabel() {
        return label;
    }

    public Map<String, Integer> getTargets() {
        return new HashMap<>(targets);
    }

    public int setTarget(String target, int weight) {
        if (target == null) {
            throw new IllegalArgumentException("target must not be null");
        }
        if (weight < 0) {
            throw new IllegalArgumentException("weight must be nonnegative");
        }
        Integer previous = weight == 0 ? targets.remove(target) : targets.put(target, weight);
        checkRep();
        return previous == null ? 0 : previous;
    }

    @Override
    public String toString() {
        return label + " -> " + targets;
    }
}
