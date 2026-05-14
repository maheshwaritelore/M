// 5.SUM OF N ELEMENTS (MPI)
// SUM OF N ELEMENTS USING MPI (MPJ Express)

import mpi.MPI;

public class ArraySumMPI {

    public static void main(String[] args) {

        // Initialize MPI
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        // Sample array
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        int n = array.length;

        int localSum = 0;
        int[] globalSum = new int[1];

        // Calculate start and end index for each process
        int startIndex = rank * (n / size);

        int endIndex;

        if (rank == size - 1) {
            endIndex = n - 1;
        } else {
            endIndex = startIndex + (n / size) - 1;
        }

        // Calculate local sum
        for (int i = startIndex; i <= endIndex; i++) {
            localSum += array[i];
        }

        System.out.println("Process " + rank + " local sum = " + localSum);

        // Reduce all local sums into global sum at root process (rank 0)
        MPI.COMM_WORLD.Reduce(
                new int[]{localSum}, 0,
                globalSum, 0,
                1,
                MPI.INT,
                MPI.SUM,
                0
        );

        // Print global sum at root process
        if (rank == 0) {
            System.out.println("Global Sum = " + globalSum[0]);
        }

        // Finalize MPI
        MPI.Finalize();
    }
}

/*
===============steps=====================
wget https://downloads.sourceforge.net/project/mpjexpress/releases/mpj-v0_44.tar.gz
 

tar -xvzf mpj-v0_44.tar.gz
 

sudo mv mpj-v0_44 /opt/mpj
 

nano ~/.bashrc
//put this 3 lines at the bottom of editor
    export MPJ_HOME=/opt/mpj
    export PATH=$PATH:$MPJ_HOME/bin
    export CLASSPATH=$MPJ_HOME/lib/mpj.jar:
 

Press Ctrl + O
Press Enter
Ctrl+x

source ~/.bashrc
 

javac -cp .:$MPJ_HOME/lib/mpj.jar ArraySumMPI.java
 

$MPJ_HOME/bin/mpjrun.sh -np 4 ArraySumMPI

*/