#include <iostream>
#include <string>
#include <ctime>
#include <vector>
using namespace std;

//output sequence in matrix format
void outputMatrix(string sequence);
//find all letters in sequence equals first word letter
void wordFinder(string sequence, string word);
//check the result for readiness and all neighbor letters
void neighborChecker(int currentLetter, int depth, vector<int> result, string sequence, int size, string word);
//check every neighbor letters
void neighborCheckerHelper(int nextLetter, int currentLetter, int depth, vector<int> result, string sequence, int size, string word);
//output result-sequense in correct format
void outputResult(vector<int> result, int size);
//test
double test(string sequence, string word);

//program find all possible sequences and print them
int main() {
	// Tests
	test("SATORAREPOTENETOPERAROTAS", "SATOR");
	test("SATORAREPOTENETOPERAROTAS", "TENET");
	test("SATORAREPOTENETOPERAROTAS", "NENEN");
	test("SATORAREPOTENETOPERAROTAS", "TATO");
	test("SATORAREPOTENETOPERAROTAS", "RASA");
	test("SATORAREPOTENETOPERAROTAS", "A");
	test("QLGNAEKIRLRNGEAE", "KING");

	// Your test
	string sequence, word;
	cout << "Print sequence and word:\n";
	cin >> sequence;
	cin >> word;
	
	test(sequence, word);

	system("pause");
	return 0;
}

void outputMatrix(string sequence) {
	int size = sqrt(sequence.size());
	for (int i = 0; i < size; i++)
	{
		cout << (char)((!i) ? '[' : ' ');
		for (int j = 0; j < size; j++) {
			cout << '\'' << sequence[size * i + j] << "\'";
			cout << (char)((size * i + j != size * size - 1) ? ',' : ']');
		}
		cout << endl;
	}
}
void wordFinder(string sequence, string word) {
	vector<int> result = {};
	int size = sqrt(sequence.size());
	int index = 0;
	//find all "start"-letters, e.g. "TENET" have two "start"-letters "T"
	while (sequence.find(word[0], index) != string::npos)
	{
		neighborChecker(sequence.find(word[0], index), 0, result, sequence, size, word);
		index = sequence.find(word[0], index) + 1;
	}
}
void neighborChecker(int currentLetter, int depth, vector<int> result, string sequence, int size, string word) {
	result.push_back(currentLetter);
	//check readiness
	if (depth == word.size() - 1) { outputResult(result, size); return; };
	//find neigbors for all fourth sides
	int topLetter = currentLetter - size;
	int bottomLetter = currentLetter + size;
	int leftLetter = currentLetter - 1;
	int rigthLetter = currentLetter + 1;
	neighborCheckerHelper(topLetter, currentLetter, depth, result, sequence, size, word);
	neighborCheckerHelper(bottomLetter, currentLetter, depth, result, sequence, size, word);
	neighborCheckerHelper(leftLetter, currentLetter, depth, result, sequence, size, word);
	neighborCheckerHelper(rigthLetter, currentLetter, depth, result, sequence, size, word);
}
void neighborCheckerHelper(int nextLetter, int currentLetter, int depth, vector<int> result, string sequence, int size, string word) {
	++depth;
	//check being nextLetter near currentLetter
	if ((nextLetter < 0) || (nextLetter >= size * size) ||
		(currentLetter % size == 0 && nextLetter % size == size - 1) ||
		(currentLetter % size == size - 1 && nextLetter % size == 0))
	{return;}
	//check being nextLetter correct
	if (sequence[nextLetter] == word[depth]) {
		neighborChecker(nextLetter, depth, result, sequence, size, word);
	}
}
void outputResult(vector<int> result, int size) {
	for (size_t i = 0; i < result.size(); i++)
	{
		cout << '[' << result[i] / size << ',' << result[i] % size << ']';
		cout << (string)(i != result.size() - 1 ? "->" : "\n");
	}
}
double test(string sequence, string word) {
	cout << "Test sequence: " << sequence << endl;
	cout << "Test word: " << word << endl;
	//check sequence for correctness
	if (sqrt(sequence.size()) * sqrt(sequence.size()) != sequence.size()) {
		cout << "Incorrect data, please check the sequence" << endl;
		return 0;
	}
	//print matrix
	outputMatrix(sequence);
	//timer
	clock_t start = clock();
	wordFinder(sequence, word);
	clock_t end = clock();
	cout << "Time: " << (end - start) / 1000. << " seconds" << endl << endl;
	return (end - start) / 1000.;
}