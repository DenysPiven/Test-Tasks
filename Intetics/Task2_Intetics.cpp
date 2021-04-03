#include <iostream>
using namespace std;

bool checkReduce(string line);
string transform(string line);
string reduce(string line);
string step(string line);
string lookOver(string line, bool paramOfActionram);

int main(int argc, char* argv[]) {

	string line = "";
	for (size_t i = 1; i < argc; i++)
	{
		line += argv[i];
	}

	cout << line << endl;
	while (line.size() > 1) {
		line = step(line);
		cout << line << endl;
	}

	system("pause");
	return 0;
}

bool checkReduce(string line) {
	if (lookOver(line, false) == "true") {
		return true;
	}
	return false;
}
string transform(string line) {
	switch (atoi(line.c_str()))
	{
	case 0:
		return "0000";
	case 1:
		return "1000";
	case 10:
		return "0001";
	case 11:
		return "0010";
	case 100:
		return "0000";
	case 101:
		return "0010";
	case 110:
		return "1011";
	case 111:
		return "1011";
	case 1000:
		return "0100";
	case 1001:
		return "0101";
	case 1010:
		return "0111";
	case 1011:
		return "1111";
	case 1100:
		return "1101";
	case 1101:
		return "1110";
	case 1110:
		return "0111";
	case 1111:
		return "1111";
	}
	return line;
}
string reduce(string line) {

	if (line.size() == 4 || line.size() == 1) {
		return line.substr(0, 1);
	}

	//create empty smaller triangle
	string smallTriangle = "";
	for (int i = 0; i < (line.size()) / 4; i++)
	{
		smallTriangle += " ";
	}
	//number of 1-cells triangles we should skip
	int skips = 7;
	//number of 4-cells triangles in front in row
	int trianglesInFrontInRow = 3;
	//number of 4-cells triangles in previous in row
	int trianglesInPreviousRow = trianglesInFrontInRow;
	//index of element in small triangle
	int index = (line.size() - 1) / 4;
	smallTriangle[index] = line[line.size() - 1];
	for (int i = line.size() - 5; i >= 0;)
	{
		if (trianglesInFrontInRow > 0) {
			index--;
			smallTriangle[index] = line[i];
			i -= 2;
			trianglesInFrontInRow--;
		}
		else {
			i += 2;
			i -= skips + 1;
			trianglesInFrontInRow = trianglesInPreviousRow + 2;
			trianglesInPreviousRow = trianglesInFrontInRow;
			skips += 4;
		}
	}
	return smallTriangle;
}
string step(string line) {

	bool reduceAtLeastOnce = false;
	while(checkReduce(line)) {
		line = reduce(line);
		reduceAtLeastOnce = true;
	}
	if (reduceAtLeastOnce) { return line; }
	
	return lookOver(line, true);;
}
string lookOver(string line, bool paramOfAction) {
	if (line.size() == 1) { return "false"; }
	//check if we should reduce
	bool reduceChecker = true;
	//distance between root and other elements of 4-cells triangle
	int distance = 1;
	//where direct a 4-cells triangle (uppside-down or not)
	bool direction = true;
	//shows how many 4-cells triangel should be normal in current interval of turns
	int numberOfNormalTriangles = 1;
	//shows how many 4-cells triangel should be upside-down in current interval of turns
	int numberOfUpsideDownTriangles = 0;
	//counts how many 4-cells triangel of current type we gone
	int counter = 0;
	for (int i = line.size() - 1; i >= 0; --i)
	{
		if (i % 4 == 3) {
			string fourCellsTriangle = line.substr(i, 1);
			//determines the index of the three elements of 4-cells triangle
			int elem = (int)(direction ? i - distance - 2 : i + distance);
			fourCellsTriangle.insert(0, line.substr(elem, 3));

			//if paramOfAction we transform fourCellsTriangle else we only check it on reduce
			if (paramOfAction) {
				fourCellsTriangle = transform(fourCellsTriangle);
				line[i] = fourCellsTriangle[3];
				line.replace(elem, 3, fourCellsTriangle.substr(0, 3));
			}
			else {
				if (fourCellsTriangle[0] != fourCellsTriangle[1] ||
					fourCellsTriangle[1] != fourCellsTriangle[2] ||
					fourCellsTriangle[2] != fourCellsTriangle[3]) {
					reduceChecker = false;
				}
			}

			counter++;
			if (direction) {
				if (numberOfNormalTriangles == counter) {
					direction = false;
					counter = 0;
					numberOfNormalTriangles++;
				}
			}
			if (!direction) {
				if (numberOfUpsideDownTriangles == counter) {
					direction = true;
					counter = 0;
					numberOfUpsideDownTriangles++;
					distance += 4;
				}
			}
		}
	}
	if (paramOfAction) {
		return line;
	}
	else {return reduceChecker ? "true" : "false";}
}
