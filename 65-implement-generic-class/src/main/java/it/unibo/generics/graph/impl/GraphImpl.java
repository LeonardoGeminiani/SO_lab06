package it.unibo.generics.graph.impl;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import it.unibo.generics.graph.api.Graph;

public final class GraphImpl<N>  implements Graph<N>{
    private final Map<N, Set<N>> edges;

    public GraphImpl() {
        this.edges = new HashMap<>();
    }

    @Override
    public void addNode(N node) {
        edges.put(Objects.requireNonNull(node, "the node must be non null"), new HashSet<>());
    }

    @SafeVarargs
    private boolean nodeExist(final N... nodes){
        for (final N node : nodes) {
            if(!edges.containsKey(node)){
                return false;
            }
        }
        return true;
    }

    @Override
    public void addEdge(N source, N target) {
        if(!nodeExist(source, target)){
            throw new IllegalArgumentException("an input node does not exist in graph");
        }

        var sourceEdges = edges.get(source);
        if(sourceEdges == null){
            throw new IllegalStateException("the edges Set can't be null");
        }

        sourceEdges.add(target);
    }

    @Override
    public Set<N> nodeSet() {
        return edges.keySet();
    }

    @Override
    public Set<N> linkedNodes(N node) {
        if(!nodeExist(node)){
            throw new IllegalArgumentException("input node does not exist in graph");
        }

        return edges.get(node);
    }

    @Override
    public List<N> getPath(N source, N target) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPath'");
    }
    
}
