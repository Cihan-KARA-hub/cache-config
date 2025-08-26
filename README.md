# 🚀 Caching (Önbellekleme)

  - Belirli zamanlarda değişmeyen verilerde süreli veri tabanına sorgu atmak maliyetlidir.
      Bu maiyet iki tiptir. Birincisi veri tabanı bağlantısını meşgul eder, ikinicisi ise
     veri tabanına sorgu atıp sonuç almak zaman alır çünkü veri tabanı diskte çalışır.
       Cacheler ise RAM de barındırılır. Hız açısından değerlendirirsek : CPU > RAM > Disk

## Farklı Cache yöntemleri vardır
  
   ### First Level Cache :
     
       - Her session için bir cacheleme yapar ama diğer sessionlar bunu göremez.
       
       Hibernates kullanıyorsanız default olarak bu vardır. Session bittiğinde  cache ölür.
       
       Single Transaction scope kullanılmalı.
        ---
   ### Second Level Cache :
     
       - Second Level Cache, oturumlar arasında paylaşılan bir önbellektir.
       
           Session Factory içerisinde yer alır. Daha global bir yapıdadır.
           
          Yani birden fazla oturum (session) arasında veriler paylaşılarak,
          
          aynı veri birden fazla oturum tarafından kullanılabilir.
          
          Bu sayede, oturumlar kapandıktan sonra bile aynı veri sorgulandığında 
          
          veritabanına gitmek yerine cache’den alınır. Hibernate kullanıyorsanız
          
          bu özelliği aktif hale getirebilirsiniz.
          ---
         
   ### Distributed Cache (Redis) :
     
        - Distributed Cache yönteminde, Cache dataları uygulamanın ayağa kalktığı 
        
           host işletim sisteminin ram belleğinde tutulmaz.
        
           Bu yöntemde cache dataları ayrı bir cache service inde
           
           tutulur.Tek dezavatajı in-memory cache yöntemine göre daha yavaştır.

           
        - Serilize olmasına dikkat edilmeli. Bunun için Dto nesneleri  kullanılabilir.
        ---


   ### In-Memory Cache (Caffaine) :
     
        - En hızlısı.
        
        - Herşeyi önbellekte tutabilirisn.
        
        - Kapasite dolunca az kullanılan verileri siler ve yoluna devam eder.
        
        - Single Replica Instance kullanılmalı
        ---


   ### Hybrid Cache (Pub/Sub):
     
        - Producer ve Consumer gibi davranan sistemlerdir.
        
        - Redis ile gerçekleştirebilirsin.
        
        - L1 -> In-Memory  L2 -> Redis gibi kullanabilirisin.
        
        - İki adet Replica Instance olsun. ikisinde de In-Memory Cache yap. Redise commit at   
        ---


 # 🚀 PROJE 

   Projede redis docker üzerinde kurulmuştur. Docker-compose.yml dosyası ile ayağa kaldırabilirsiniz. Kod içerisinde önemli buluduğum noktaların gerekli açıklamaları bulabilirsiniz.  
 
     
