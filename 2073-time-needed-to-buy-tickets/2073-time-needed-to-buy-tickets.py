from collections import deque

class Solution:
    def timeRequiredToBuy(self, tickets: list[int], k: int) -> int:
        q = deque(tickets)
        i = q[k]
        l = len(tickets) - 1
        count = 0
        s = 0
        j = 0

        while q:
            m = q.popleft() - 1
            s += 1

            if j == k and count == i - 1:
                return s

            if m > 0:
                q.append(m)
                j += 1
            else:
                l -= 1
                if j < k:
                    k -= 1

            if j > l:
                count += 1
                j = 0

        return s