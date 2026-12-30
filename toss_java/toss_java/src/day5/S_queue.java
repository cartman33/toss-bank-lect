package day5;

public class S_queue {

    //[요구사항]
    //배열로 큐와 원형 큐를 직접 구현한다.


    // 큐
    //먼저 넣은 것이 먼저 나온다 (FIFO)
    //꺼낼때마다 뒤 값들을 한 칸씩 앞으로 땡긴다.

    static final int SIZE = 5;

    static int[] queue = new int[SIZE];
    static int queueCnt = 0;

    public static void enqueue(int value) {
        if (queueCnt == SIZE) {
            System.out.println("큐가 가득참");
            return;
        }

        queue[queueCnt] = value; //큐의 큐카운트에 value를 넣음 = enqueue
        queueCnt++;
    }

    public static int dequeue() { //반환하고 끝냄
        if (queueCnt == 0) { //꺼낼게 없으면 종료
            return -1;
        }

        int value = queue[0];

        for (int i = 0; i < queueCnt - 1; i++) {
            queue[i] = queue[i + 1]; //i에 i+1 인덱스의 값 넣기
        }
        queueCnt--;
        return value;
    }

    public static void printQueue() {
        for (int i = 0; i < queueCnt; i++) {
            System.out.print(queue[i]);
            if (i < queueCnt - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    public static void cqEnqueue(int value) {
        if (cqCnt == SIZE) {
            System.out.println("원형 큐가 가득 찼습니다");
            return;
        }

        cq[rear] = value; //원형큐 [rear] 에 value 집어넣기
        rear = (rear + 1) % SIZE; //rear는 +1의 SIZE를 나눈 나머지값 ex) 1 % 5 = 1, 2 % 5 = 2
        cqCnt++;
    }

    public static int cqDequeue() {
        if (cqCnt == 0) {
            System.out.println("원형 큐가 비어있습니다");
            return -1;
        }

        int value = cq[rear];
        front = (rear + 1) % SIZE;
        cqCnt--;

        return value; //value return
    }

    public static void printCq() {
        for (int i = 0; i < cqCnt; i++) {
            System.out.print(cq[front-1] % SIZE); //cq[front-1] 의 SIZE를 나눈 나머지값을 출력
            if (i < cqCnt - 1) {
                System.out.print(", ");
            }
        }
    }

    //===원형 큐 ===
    // 당기기 없이 front(꺼낼위치), rear(넣을 위치)만 움직인다.
    // 끌 칸 다음은 다시 0번칸 -> (위치 + 1) % SIZE = 1 % 5 = 1, 2 % 5 = 2
    static int[] cq = new int[SIZE]; //SIZE만큼 circlequeue인 cq 생성
    static int front = 0, rear = 0, cqCnt = 0; //front, rear, cnt(횟수)

    public static void main(String[] args) {
        System.out.println("===큐====");
        enqueue(1);
        enqueue(2);
        enqueue(3);

        printQueue();
        System.out.println("dequeue : " + dequeue());
        printQueue();


        System.out.println("==== 원형 큐 ====");
        for (int i = 1; i <= SIZE; i++) {
            cqEnqueue(i);
        }
        System.out.println("cq dequeue : " + cqDequeue());
        System.out.println("cq dequeue : " + cqDequeue());
        cqEnqueue(6);
        cqEnqueue(7);

        printCq();
        System.out.println("dequeue : " + dequeue());
    }
}
