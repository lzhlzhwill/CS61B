import jh61b.utils.Reflection;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.google.common.truth.Truth.assertThat;
import static com.google.common.truth.Truth.assertWithMessage;

/** Performs some basic linked list tests. */
public class LinkedListDeque61BTest {

    @Test
    /** In this test, we have three different assert statements that verify that addFirst works correctly. */
    public void addFirstTestBasic() {
        Deque61B<String> lld1 = new LinkedListDeque61B<>();

        lld1.addFirst("back"); // after this call we expect: ["back"]
        assertThat(lld1.toList()).containsExactly("back").inOrder();

        lld1.addFirst("middle"); // after this call we expect: ["middle", "back"]
        assertThat(lld1.toList()).containsExactly("middle", "back").inOrder();

        lld1.addFirst("front"); // after this call we expect: ["front", "middle", "back"]
        assertThat(lld1.toList()).containsExactly("front", "middle", "back").inOrder();
    }

    @Test
    /** In this test, we use only one assertThat statement. IMO this test is just as good as addFirstTestBasic.
     *  In other words, the tedious work of adding the extra assertThat statements isn't worth it. */
    public void addLastTestBasic() {
        Deque61B<String> lld1 = new LinkedListDeque61B<>();

        lld1.addLast("front"); // after this call we expect: ["front"]
        lld1.addLast("middle"); // after this call we expect: ["front", "middle"]
        lld1.addLast("back"); // after this call we expect: ["front", "middle", "back"]
        assertThat(lld1.toList()).containsExactly("front", "middle", "back").inOrder();
    }

    @Test
    /** This test performs interspersed addFirst and addLast calls. */
    public void addFirstAndAddLastTest() {
        Deque61B<Integer> lld1 = new LinkedListDeque61B<>();

        lld1.addLast(0);   // [0]
        lld1.addLast(1);   // [0, 1]
        lld1.addFirst(-1); // [-1, 0, 1]
        lld1.addLast(2);   // [-1, 0, 1, 2]
        lld1.addFirst(-2); // [-2, -1, 0, 1, 2]

        assertThat(lld1.toList()).containsExactly(-2, -1, 0, 1, 2).inOrder();
    }

    @Test
    /** Tests isEmpty and size on empty, non-empty, and emptied deques. */
    public void testSizeAndIsEmpty() {
        Deque61B<String> lld = new LinkedListDeque61B<>();

        // 1. 初始空队列
        assertThat(lld.isEmpty()).isTrue();
        assertThat(lld.size()).isEqualTo(0);
        assertThat(lld.toList()).isEmpty();

        // 2. 逐步添加元素
        lld.addFirst("a");
        assertThat(lld.isEmpty()).isFalse();
        assertThat(lld.size()).isEqualTo(1);

        lld.addLast("b");
        assertThat(lld.isEmpty()).isFalse();
        assertThat(lld.size()).isEqualTo(2);

        // 3. 删除元素直到再次变空
        lld.removeFirst();
        assertThat(lld.size()).isEqualTo(1);
        assertThat(lld.isEmpty()).isFalse();

        lld.removeLast();
        assertThat(lld.size()).isEqualTo(0);
        assertThat(lld.isEmpty()).isTrue();
        assertThat(lld.toList()).isEmpty();
    }

    @Test
    /** Tests iterative get on empty deque, valid indices, negative indices, and out-of-bounds indices. */
    public void testGet() {
        Deque61B<String> lld = new LinkedListDeque61B<>();

        // 1. 空队列边界
        assertThat(lld.get(0)).isNull();
        assertThat(lld.get(-1)).isNull();
        assertThat(lld.get(5)).isNull();

        // 2. 正常元素读取
        lld.addLast("front");
        lld.addLast("middle");
        lld.addLast("back");

        assertThat(lld.get(0)).isEqualTo("front");
        assertThat(lld.get(1)).isEqualTo("middle");
        assertThat(lld.get(2)).isEqualTo("back");

        // 3. 负数及越界索引
        assertThat(lld.get(-1)).isNull();
        assertThat(lld.get(-100)).isNull();
        assertThat(lld.get(3)).isNull();
        assertThat(lld.get(28723)).isNull();
    }

    @Test
    /** Tests recursive getRecursive on empty deque, valid indices, negative indices, and out-of-bounds indices. */
    public void testGetRecursive() {
        Deque61B<String> lld = new LinkedListDeque61B<>();

        // 1. 空队列边界
        assertThat(lld.getRecursive(0)).isNull();
        assertThat(lld.getRecursive(-1)).isNull();
        assertThat(lld.getRecursive(5)).isNull();

        // 2. 正常元素读取
        lld.addLast("front");
        lld.addLast("middle");
        lld.addLast("back");

        assertThat(lld.getRecursive(0)).isEqualTo("front");
        assertThat(lld.getRecursive(1)).isEqualTo("middle");
        assertThat(lld.getRecursive(2)).isEqualTo("back");

        // 3. 负数及越界索引
        assertThat(lld.getRecursive(-1)).isNull();
        assertThat(lld.getRecursive(-100)).isNull();
        assertThat(lld.getRecursive(3)).isNull();
        assertThat(lld.getRecursive(28723)).isNull();
    }

    @Test
    /** Tests removeFirst and removeLast including empty, single-element, and add-after-empty edge cases. */
    public void testRemoveFirstAndRemoveLast() {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();

        // 1. 空队列删除必须返回 null 且 size 保持 0
        assertThat(lld.removeFirst()).isNull();
        assertThat(lld.removeLast()).isNull();
        assertThat(lld.size()).isEqualTo(0);

        // 2. 单元素队列用 removeFirst 删空，再重新添加
        lld.addFirst(10);
        assertThat(lld.removeFirst()).isEqualTo(10);
        assertThat(lld.isEmpty()).isTrue();
        assertThat(lld.size()).isEqualTo(0);
        assertThat(lld.toList()).isEmpty();

        // 3. 单元素队列用 removeLast 删空，再重新添加
        lld.addLast(20);
        assertThat(lld.removeLast()).isEqualTo(20);
        assertThat(lld.isEmpty()).isTrue();
        assertThat(lld.size()).isEqualTo(0);
        assertThat(lld.toList()).isEmpty();

        // 4. 删空后重新混合添加与删除
        lld.addLast(1);   // [1]
        lld.addLast(2);   // [1, 2]
        lld.addFirst(0);  // [0, 1, 2]
        lld.addLast(3);   // [0, 1, 2, 3]

        assertThat(lld.removeFirst()).isEqualTo(0); // [1, 2, 3]
        assertThat(lld.removeLast()).isEqualTo(3);  // [1, 2]
        assertThat(lld.toList()).containsExactly(1, 2).inOrder();
        assertThat(lld.size()).isEqualTo(2);

        assertThat(lld.removeFirst()).isEqualTo(1); // [2]
        assertThat(lld.removeLast()).isEqualTo(2);  // []
        assertThat(lld.isEmpty()).isTrue();
        assertThat(lld.removeFirst()).isNull();
        assertThat(lld.removeLast()).isNull();
    }

    @Test
    /** Tests storing null elements inside the deque. */
    public void testNullElements() {
        Deque61B<String> lld = new LinkedListDeque61B<>();
        lld.addFirst(null);
        lld.addLast("a");
        lld.addFirst(null);

        assertThat(lld.size()).isEqualTo(3);
        assertThat(lld.isEmpty()).isFalse();
        assertThat(lld.get(0)).isNull();
        assertThat(lld.get(1)).isNull();
        assertThat(lld.getRecursive(2)).isEqualTo("a");
        assertThat(lld.removeFirst()).isNull();
        assertThat(lld.size()).isEqualTo(2);
    }
}