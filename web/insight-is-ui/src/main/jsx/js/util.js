module.exports = {
 
 formatAmt : function(num, de) {
	 if(num==null || num=='' || num=='NULL'){
	   return '0';
	 }else{
       
	   var n=parseFloat(Math.round(num * Math.pow(10,de)) / Math.pow(10,de)).toFixed(de);
	   
       var parts = n.toString().split(".");
       parts[0] = parts[0].replace(/\B(?=(\d{3})+(?!\d))/g, ",");
       return parts.join(".");
	   
     }
 }
 
 ,isNumeric : function(num){
    return !isNaN(num)
 }
    
};


