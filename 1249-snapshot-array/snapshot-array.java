class SnapshotArray {

    class Pair {
        int snapId;
        int val;

        Pair(int snapId, int val) {
            this.snapId = snapId;
            this.val = val;
        }
    }

    List<Pair>[] history;
    int snapId;

    public SnapshotArray(int length) {
        snapId = 0;
        history = new ArrayList[length];

        for (int i = 0; i < length; i++) {
            history[i] = new ArrayList<>();
            history[i].add(new Pair(0, 0));
        }
    }

    public void set(int index, int val) {
        List<Pair> list = history[index];

        Pair last = list.get(list.size() - 1);

        if (last.snapId == snapId) {
            last.val = val;
        } else {
            list.add(new Pair(snapId, val));
        }
    }

    public int snap() {
        return snapId++;
    }

    public int get(int index, int snap_id) {
        List<Pair> list = history[index];

        int low = 0;
        int high = list.size() - 1;
        int ans = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (list.get(mid).snapId <= snap_id) {
                ans = list.get(mid).val;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return ans;
    }
}
