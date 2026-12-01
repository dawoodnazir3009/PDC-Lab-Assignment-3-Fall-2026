# Question 4 Scatter and Gather

## How the data moves
Start four ranks and set rank 0 as the root. Rank 0 fills an array with the integers 1 through 16. Scatter divides that array into four consecutive blocks and gives one block to each rank, including rank 0. Each rank doubles its own four values. Gather takes one block from each rank and places it in rank order into a separate 16-element array on rank 0.

| Rank | Values received | Values after doubling |
| --- | --- | --- |
| 0 | 1, 2, 3, 4 | 2, 4, 6, 8 |
| 1 | 5, 6, 7, 8 | 10, 12, 14, 16 |
| 2 | 9, 10, 11, 12 | 18, 20, 22, 24 |
| 3 | 13, 14, 15, 16 | 26, 28, 30, 32 |




Every rank in the communicator calls Scatter, then Gather, using the same root. The root alone fills the input and prints the gathered result. Each rank runs the same local doubling loop.





## The nine arguments


Both methods use the argument order shown below. Counts and offsets are measured in elements for this integer-array example.

| Argument | Scatter | Gather |
| --- | --- | --- |
| sendbuf | The root's 16-element input array | The calling rank's four doubled values |
| sendoffset | 0, the start of the root input | 0, the start of the local block |