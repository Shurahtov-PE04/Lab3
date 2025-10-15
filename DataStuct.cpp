#include <iostream>
#include <queue>
#include <vector>
#include <algorithm>
using namespace std;

int getMin(priority_queue<int> heap) {
	if (heap.empty()) {
		throw runtime_error("Heap is empty");
	}
	int min_el = INT_MAX;
	while (!heap.empty()) {
		min_el = min(min_el, heap.top());
		heap.pop();
	}
	return min_el;
}

int main() {
	setlocale(LC_ALL, "");
	priority_queue<int> maxHeap;
	maxHeap.push(5);
	maxHeap.push(2);
	maxHeap.push(10);
	maxHeap.push(1);
	cout << "Max элемент кучи: " << maxHeap.top() << endl;
	cout << "Размер кучи: " << maxHeap.size() << endl;

	
	cout << "Min элемент кучи: " << getMin(maxHeap) << endl; 

	return 0;
}
