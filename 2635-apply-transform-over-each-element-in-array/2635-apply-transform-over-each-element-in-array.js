/**
 * @param {number[]} arr
 * @param {Function} fn
 * @return {number[]}
 */
var map = function(arr, fn) {

    let result = [];

    arr.forEach((x,i) => result.push(fn(x,i)));

    return result;  
};