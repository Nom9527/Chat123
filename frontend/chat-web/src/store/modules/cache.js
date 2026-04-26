import { defineStore } from 'pinia'
import { getDepts, getRoles } from '@/api'
import { tree2List } from '@/utils'

export const useCacheStore = defineStore('cache', {
    state: () => ({
        roles: [],
        depts: []
    }),
    getters: {
        deptList: (state) => tree2List(state.depts)
    },
    actions: {
        async loadDepts() {
            this.depts = await getDepts()
        },
        async loadRoles(){
            this.roles = await getRoles()
        },
        findDeptGroup (id) {
            const group = []
            const dept = this.deptList.find(item => item.id == id)
            if (dept) {
                group.push(dept)
                if (dept.pid && dept.pid != 0) {
                    group.unshift(...this.findDeptGroup(dept.pid))
                }
            }
            return group
        }
    }
})
