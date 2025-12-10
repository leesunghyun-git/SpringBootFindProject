const foodApp = Vue.createApp({
			data(){
				return{
					list:[],
					page:1,
					totalPage:0,
					endPage:0,
					startPage:0,
					address:'마포'
				}
			},
			mounted(){
				this.dataRecv()
			},
			methods:{
				async dataRecv(){
					await axios.get('http://localhost/food/find_vue/',{
						params:{
							page:this.page,
							address:this.address
						}
					}).then(res=>{
						data = res.data
						this.list=data.list
						this.totalPage=data.totalPage
						this.endPage=data.endPage
						this.startPage=data.startPage
					})
				},
				range(start,end){
					let arr = []
					let len = end-start
					for (let i=0;i<=len;i++)
					{
						arr[i]=start
						start++
					}
				return arr
				},
				pageChange(i){
					this.page = i
					this.dataRecv()
				},
				find(){
					if(this.address=="")
					{
						this.$refs.addr.focus()
						return
					}
					this.page=1
					this.dataRecv()
				}
				
			}
			
		})
		foodApp.config.compilerOptions.delimiters=['((','))']
		foodApp.mount(".container")