/*let fourletterwords=(arr)=>{
    let result=arr.filter(i=>i.length==4)
    return result;
}
console.log(fourletterwords(["john","shiva","rithika"]))*/

function filtering(arr){
    let result=[]
    for(i=0;i<arr.length;i++){
        if(arr[i].length==4){
            result.push(arr[i])
        }
    }
    return result;

}
console.log(filtering(["john","rama","selvakumar"]))
