class Solution {
    /**
     * @param {string[]} strs
     * @returns {string}
     */
    encode(strs) {
       let encoded = '';
        
        for (let str of strs) {
            encoded += str.length + '#' + str;
        }
        
        return encoded;
    }  

    /**
     * @param {string} str
     * @returns {string[]}
     */
    decode(str) {
    let result = [];
    let i = 0;
    
    while(i < str.length)
    {
        let j = str.indexOf('#',i);
        let length = parseInt(str.substring(i,j));
        result.push(str.substring(j + 1, j + 1 + length));
        i = j + 1 + length;
    }
    return result;
    }
}
