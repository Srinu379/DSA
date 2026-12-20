int count = 0;
int flag = 0;

int bfs(int[][] arr) {

    for (int i = 0; i < arr.length; i++) {

        for (int j = 0; j < arr[0].length; j++) {

            if (arr[i][j] == 2) {
                Q.add(new Pair(i, j));
            }
        }
    }

    while (!Q.isEmpty()) {

        size = Q.size();
        flag = 0;

        for (int i = 0; i < size; i++) {

            Pair pair = Q.poll();

            Row = pair.row;
            Col = pair.col;

            for (int j = -1; j <= 1; j++) {

                for (int k = -1; k <= 1; k++) {

                    if (Row + j >= 0 &&
                        Row + j < arr.length &&
                        Col + k >= 0 &&
                        Col + k < arr[0].length &&
                        ((j != 0 && k == 0) ||
                         (j == 0 && k != 0))) {

                        if (arr[Row + j][Col + k] == 1) {

                            flag = 1;

                            Q.add(new Pair(Row + j, Col + k));

                            arr[Row + j][Col + k] = 2;
                        }
                    }
                }
            }
        }

        if (flag > 0)
            count++;
    }

    flag = 0;

    for (int i = 0; i < arr.length; i++) {

        for (int j = 0; j < arr[0].length; j++) {

            if (arr[i][j] == 1) {
                flag = 1;
                break;
            }
        }
    }

    if (flag == 1)
        return -1;

    return count;
}