import numpy as np

class Solution:
    def friendRequests(self, n: int, restrictions: list[list[int]], requests: list[list[int]]) -> list[bool]:
        E = np.eye(n, dtype=bool)
        F = np.zeros((n, n), dtype=bool)
        for x, y in restrictions:
            F[x, y] = True
            F[y, x] = True
        rep = list(range(n))

        def find_rep(node: int) -> int:
            while rep[node] != node:
                rep[node] = rep[rep[node]]
                node = rep[node]
            return node

        result: list[bool] = []
        for u, v in requests:
            ru, rv = find_rep(u), find_rep(v)

            if ru == rv:
                result.append(True)
                continue

            if np.any(F[ru] & E[rv]):
                result.append(False)
            else:
                E[ru] |= E[rv]
                F[ru] |= F[rv]
                E[rv] = False
                rep[rv] = ru
                result.append(True)

        return result        
