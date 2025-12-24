const cart= ["jesy", "jeni", "jansi"];
const prom=mycart(cart);
console.log(prom);
prom.then(function(orderId)
{
console.log(orderId);
})
.catch(function(err){
    console.log(err);
});
function mycart(cart)
{
    const pr=new Promise(function(resolve,reject){
        if(!valid(cart))
        {
            const err=new Error("Cart is empty");
            reject(err);
        }
        const id="1234";
        if(id)
        { setTimeout(function() 
        {
            resolve(id);
        }, 5000);
            
        }
    
});
return pr;
}
function valid(cart)
 {
    return false;
 }
 