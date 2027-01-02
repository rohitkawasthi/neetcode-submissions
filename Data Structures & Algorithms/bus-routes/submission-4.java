class Solution {
    /*
        buses
        0 -> [1,2,7]
        1 -> [3,6,7]

        stops
        1 -> [ {0, [2,7]} ]
        2 -> [ {0, [1,7]} ]
        3 -> [ {1, [6,7]} ]
        6 -> [ {1, [3,7]} ]
        7 -> [ {0, [1,2]}, {1, [3,6]} ]
    */

    // private Map<Integer, Set<Integer>> stopsBusAdjList;
    // private Map<Integer, Set<Integer>> busStopsAdjList;
    private record Pair(int stop, int busCount, int bus){};

    public int numBusesToDestination(int[][] routes, int source, int target) {
        Map<Integer, Set<Integer>> stopsBusAdjList = new HashMap<>();
        Map<Integer, Set<Integer>> busStopsAdjList = new HashMap<>();
        for(int i=0; i<routes.length; i++) {
            for(int stop : routes[i]) {
                stopsBusAdjList.computeIfAbsent(stop, k -> new HashSet<>()).add(i);
                busStopsAdjList.computeIfAbsent(i, k -> new HashSet<>()).add(stop);
            }
        }
        // System.out.println(stopsBusAdjList);
        // System.out.println(busStopsAdjList);

        if(source == target) {
            return 0;
        }
        int sourceBus = stopsBusAdjList.get(source)!=null ? stopsBusAdjList.get(source).iterator().next() : -1;
        if(sourceBus==-1) {
            return -1;
        }
        int targetBus = stopsBusAdjList.get(target)!=null ? stopsBusAdjList.get(target).iterator().next() : -1;
        if(targetBus==-1) {
            return -1;
        }

        Queue<Pair> queue = new ArrayDeque<>();
        queue.add(new Pair(source, 1, sourceBus));
        Map<Integer, Integer> minBuses = new HashMap<>();
        minBuses.put(source, 1);
        Set<Integer> visitedBuses = new HashSet<>();

        while(!queue.isEmpty()) {
            Pair pair = queue.poll();
            // System.out.println(pair.bus);
            if(busStopsAdjList.getOrDefault(pair.bus, new HashSet<>()).contains(target)) {
                return pair.busCount;
            }

            int currMinBuses = minBuses.get(pair.stop);
            for(int bus : stopsBusAdjList.get(pair.stop)) {
                if(!visitedBuses.add(bus)) {
                    continue;
                }
                for(int stop : busStopsAdjList.get(bus)) {
                    Integer nextMinBuses = minBuses.get(stop);
                    int busChange = bus==pair.bus || stop==pair.stop ? 0 : 1;
                    if(nextMinBuses == null) {
                        minBuses.put(stop, pair.busCount+busChange);
                        queue.add(new Pair(stop, pair.busCount+busChange, bus));
                    } else
                        if(currMinBuses+busChange<nextMinBuses) {
                            minBuses.put(stop, currMinBuses+busChange);
                            queue.add(new Pair(stop, currMinBuses+busChange, bus));
                        }
                }
            }
        }

        return -1;
    }
}