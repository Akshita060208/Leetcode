# Definition for singly-linked list.
# class ListNode(object):
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution(object):
    def mergeKLists(self, lists):
        result = None
        i = 0
        while i< len(lists):
            result = self.mergeTwoLists(result, lists[i])
            i += 1

        return result

    def mergeTwoLists(self, a ,b):
        clone= ListNode()
        curr = clone

        while a and b:
            if a.val<b.val:
                curr.next = a
                a = a.next
            else:
                curr.next = b
                b = b.next

            curr = curr.next
        curr.next = a or b
        return clone.next