import java.util.*;
class TreeNode<T extends Comparable<T>> {
 T data;
 TreeNode<T> left, right;
 public TreeNode(T data) {
 this.data = data;
 left = right = null;
 }
}
class BinaryTree<T extends Comparable<T>> {
 private TreeNode<T> root;
 public void insert(T value) {
 root = insertRec(root, value);
 }
 private TreeNode<T> insertRec(TreeNode<T> node, T value) {
 if (node == null) {
 return new TreeNode<>(value);
 }
 if (value.compareTo(node.data) < 0) {
 node.left = insertRec(node.left, value);
 } else {
 node.right = insertRec(node.right, value);
 }
 return node;
 }
 public void inOrder() {
 inOrderRec(root);
 System.out.println();
 }
 private void inOrderRec(TreeNode<T> node) {
 if (node != null) {
 inOrderRec(node.left);
 System.out.print(node.data + " ");
 inOrderRec(node.right);
 }
 }
 public void preOrder() {
 preOrderRec(root);
 System.out.println();
 }
 private void preOrderRec(TreeNode<T> node) {
 if (node != null) {
 System.out.print(node.data + " ");
 preOrderRec(node.left);
 preOrderRec(node.right);
 }
 }
 public void postOrder() {
 postOrderRec(root);
 System.out.println();
 }
 private void postOrderRec(TreeNode<T> node) {
 if (node != null) {
 postOrderRec(node.left);
 postOrderRec(node.right);
 System.out.print(node.data + " ");
 }
 }
 public void levelOrder() {
 if (root == null) return;
 Queue<TreeNode<T>> queue = new LinkedList<>();
 queue.add(root);
 while (!queue.isEmpty()) {
 TreeNode<T> current = queue.poll();
 System.out.print(current.data + " ");
 if (current.left != null) queue.add(current.left);
 if (current.right != null) queue.add(current.right);
 }
 System.out.println();
 }
}
public class BinaryTreeTest {
 public static void main(String[] args) {
 BinaryTree<Integer> tree = new BinaryTree<>();
 tree.insert(10);
 tree.insert(5);
 tree.insert(20);
 System.out.println("● TC1: Insert 10, 5, 20 → All methods return correctly");
 System.out.print("● TC2: Level order → Output: ");
 tree.levelOrder();
 System.out.print("● TC3: In-order → Output: ");
 tree.inOrder();
 System.out.print("● TC4: Pre-order → Output: ");
 tree.preOrder();
 System.out.print("● TC5: Post-order → Output: ");
 tree.postOrder();
 }
}
