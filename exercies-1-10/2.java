import java.util.ArrayList;

/**
 * You are given two non-empty linked lists representing two non-negative
 * integers. The digits are stored in reverse order, and each of their nodes
 * contains a single digit. Add the two numbers and return the sum as a linked
 * list.
 * 
 * You may assume the two numbers do not contain any leading zero, except the
 * number 0 itself.
 * 
 * 
 * Example 1:
 * Input: l1 = [2,4,3], l2 = [5,6,4]
 * Output: [7,0,8]
 * Explanation: 342 + 465 = 807.
 * Example 2:
 * 
 * Input: l1 = [0], l2 = [0]
 * Output: [0]
 * Example 3:
 * 
 * Input: l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
 * Output: [8,9,9,9,0,0,0,1]
 * 
 * 
 * Constraints:
 * 
 * The number of nodes in each linked list is in the range [1, 100].
 * 0 <= Node.val <= 9
 * It is guaranteed that the list represents a number that does not have leading
 * zeros.
 */

class Exercies2 {
  public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
    ArrayList<Integer> list1Val = new ArrayList<>();
    ArrayList<Integer> list2Val = new ArrayList<>();
    ArrayList<Integer> result = new ArrayList<>();

    for (ListNode l = l1; l != null; l = l.next) {
      list1Val.add(l.val);
    }

    for (ListNode l = l2; l != null; l = l.next) {
      list2Val.add(l.val);
    }

    int save1 = 0;

    if (list1Val.size() < list2Val.size()) {
      for (int i = 0; i < list2Val.size(); i++) {
        if (i >= list1Val.size()) {
          if (save1 == 1) {
            int sum = list2Val.get(i) + 1;
            save1 = 0;
            if (sum > 9) {
              save1 = 1;
              result.add(i, sum % 10);
            } else {
              result.add(i, sum);
            }
          } else {
            result.add(i, list2Val.get(i));
          }

        } else {
          int sum = list2Val.get(i) + list1Val.get(i);
          if (save1 == 1) {
            sum += 1;
            save1 = 0;
          }
          if (sum > 9) {
            int carry = sum % 10;
            save1 = 1;
            result.add(i, carry);
          } else {
            result.add(i, sum);
          }
        }
      }
    } else {
      for (int i = 0; i < list1Val.size(); i++) {
        if (i >= list2Val.size()) {
          if (save1 == 1) {
            int sum = list1Val.get(i) + 1;
            save1 = 0;
            if (sum > 9) {
              save1 = 1;
              result.add(i, sum % 10);
            } else {
              result.add(i, sum);
            }
          } else {
            result.add(i, list1Val.get(i));
          }

        } else {
          int sum = list2Val.get(i) + list1Val.get(i);
          if (save1 == 1) {
            sum += 1;
            save1 = 0;
          }
          if (sum > 9) {
            int carry = sum % 10;
            save1 = 1;
            result.add(i, carry);
          } else {
            result.add(i, sum);
          }
        }
        System.out.println(result);
      }
    }

    if (save1 == 1) {
      result.add(save1);
    }

    ListNode resultListNode = null;
    for (int i = result.size() - 1; i >= 0; i--) {
      resultListNode = new ListNode(result.get(i), resultListNode);
    }

    return resultListNode;
  }

  public static void main(String[] args) {
    Exercies2 sol = new Exercies2();

    ListNode l1 = new ListNode(0);
    ListNode l2 = new ListNode(7, new ListNode(3));

    ListNode result = sol.addTwoNumbers(l1, l2);

    for (ListNode l = result; l != null; l = l.next) {
      System.out.println(l.val);
    }
  }
}
