#include "SecureBox.hpp"

bool OpenBox(SecureBox& box)
{
    uint32_t m_xSize = box.getSize().first;
    uint32_t m_ySize = box.getSize().second;
    std::vector<std::vector<bool>> m_LockSwitchers;

    while(box.isLocked()) {
        m_LockSwitchers = box.getState();
        bool zeroChecker = false;
        for (uint32_t x = 0; x < m_xSize; x++)
        {
            for (uint32_t y = 0; y < m_ySize; y++)
            {
                if (m_LockSwitchers[x][y]) {
                    box.flip(x, y);
                }
                else {
                    zeroChecker = true;
                }
            }
        }
        if (!zeroChecker && box.isLocked()) {
            uint32_t m_tSize = m_xSize % 2 ? m_xSize : m_ySize;
            for (uint32_t t = 0; t < m_tSize; t++)
            {
                (m_xSize % 2) ? box.flip(t, 0): box.flip(0, t);
            }
        }
    }
    return box.isLocked();
}

int main() {
    SecureBox box(10, 10);
    std::cout << "Box is " << (!OpenBox(box) ? "opened!!!": "locked.") << "\n";
    
    system("pause");
    return 0;
}