"""
Definition of Interval:
class Interval(object):
    def __init__(self, start, end):
        self.start = start
        self.end = end
"""

class Solution:
    def canAttendMeetings(self, intervals: List[Interval]) -> bool:
        intervals.sort(key=lambda i: i.start)
        lks=-1
        lke=-1
        for interval in intervals:
            start, end = interval.start, interval.end
            if start < lke:
                return False
            if start >= lke:
                lke = end
                lks = start
        return True
