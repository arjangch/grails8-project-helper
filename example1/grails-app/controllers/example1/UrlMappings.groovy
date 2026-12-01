package example1

class UrlMappings {

    static mappings = {
        "/$namespace/$controller/$action?/$id?(.$format)?" {}
        "/$controller/$action?/$id?(.$format)?"{
            constraints {
                // apply constraints here
            }
        }

//        "/"(view:"/index")
        "/"(controller: "home", action: "index")
        "/org"(view:"/index_org")
        "/buildinfo"(view:"/buildinfo")
        "500"(view:'/error')
        "404"(view:'/notFound')
    }
}
