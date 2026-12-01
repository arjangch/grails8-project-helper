package example2

class UrlMappings {

    static mappings = {
        "/$namespace/$controller/$action?/$id?(.$format)?" {}
        "/$controller/$action?/$id?(.$format)?"{
            constraints {
                // apply constraints here
            }
        }

        "/"(view:"/index")
        "/org"(view:"/index_org")
        "500"(view:'/error')
        "404"(view:'/notFound')
    }
}
