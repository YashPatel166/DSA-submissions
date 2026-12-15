class Solution {
    /**
     * @param {string} s
     * @param {string} t
     * @return {boolean}
     */
    isAnagram(s, t) {
        if(s.length !== t.length)
        {
            return false;
        }

        const m = new Map();

        for(let char of s)
        {
            m.set(char, (m.get(char) || 0) + 1);
        }

        for(let char of t)
        {
            if(!m.has(char)) return false;
            m.set(char, (m.get(char) - 1))
            if(m.get(char) === 0) m.delete(char)
        }

    return m.size === 0;

    }

}























       






        
