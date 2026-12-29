package com.arjang

import grails.validation.ValidationException
import static org.springframework.http.HttpStatus.*

class CarsController {

    CarsService carsService

    static allowedMethods = [save: "POST", update: "PUT", delete: "DELETE"]

    def index(Integer max) {
        params.max = Math.min(max ?: 10, 100)
        respond carsService.list(params), model:[carsCount: carsService.count()]
    }

    def show(Serializable id) {
        respond carsService.get(id)
    }

    def create() {
        respond new Cars(params)
    }

    def save(Cars cars) {
        if (cars == null) {
            notFound()
            return
        }

        try {
            carsService.save(cars)
        } catch (ValidationException e) {
            respond cars.errors, view:'create'
            return
        }

        request.withFormat {
            form multipartForm {
                flash.message = message(code: 'default.created.message', args: [message(code: 'cars.label', default: 'Cars'), cars.id])
                redirect action: "show", id: cars.id, method: "GET"
            }
            '*' { respond cars, [status: CREATED] }
        }
    }

    def edit(Serializable id) {
        respond carsService.get(id)
    }

    def update(Cars cars) {
        if (cars == null) {
            notFound()
            return
        }

        try {
            carsService.save(cars)
        } catch (ValidationException e) {
            respond cars.errors, view:'edit'
            return
        }

        request.withFormat {
            form multipartForm {
                flash.message = message(code: 'default.updated.message', args: [message(code: 'cars.label', default: 'Cars'), cars.id])
                redirect action: "show", id: cars.id, method: "GET"
            }
            '*'{ respond cars, [status: OK] }
        }
    }

    def delete(Serializable id) {
        if (id == null) {
            notFound()
            return
        }

        carsService.delete(id)

        request.withFormat {
            form multipartForm {
                flash.message = message(code: 'default.deleted.message', args: [message(code: 'cars.label', default: 'Cars'), id])
                redirect action:"index", method:"GET"
            }
            '*'{ render status: NO_CONTENT }
        }
    }

    protected void notFound() {
        request.withFormat {
            form multipartForm {
                flash.message = message(code: 'default.not.found.message', args: [message(code: 'cars.label', default: 'Cars'), params.id])
                redirect action: "index", method: "GET"
            }
            '*'{ render status: NOT_FOUND }
        }
    }
}
